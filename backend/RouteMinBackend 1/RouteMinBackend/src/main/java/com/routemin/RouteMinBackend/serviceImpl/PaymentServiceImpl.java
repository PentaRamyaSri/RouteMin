package com.routemin.RouteMinBackend.serviceImpl;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.Utils;

import com.routemin.RouteMinBackend.dto.CreatePaymentOrderRequest;
import com.routemin.RouteMinBackend.dto.CreatePaymentOrderResponse;
import com.routemin.RouteMinBackend.dto.PaymentResponse;
import com.routemin.RouteMinBackend.dto.PaymentVerificationRequest;
import com.routemin.RouteMinBackend.dto.InvoiceResponseDto;
import com.routemin.RouteMinBackend.entity.Payment;
import com.routemin.RouteMinBackend.entity.Plan;
import com.routemin.RouteMinBackend.entity.Register;

import com.routemin.RouteMinBackend.enums.PaymentStatus;
import com.routemin.RouteMinBackend.enums.PaymentType;
import com.routemin.RouteMinBackend.enums.PlanType;

import com.routemin.RouteMinBackend.repository.PaymentRepository;
import com.routemin.RouteMinBackend.entity.ActionType;
import com.routemin.RouteMinBackend.service.AuditLogService;
import com.routemin.RouteMinBackend.service.CurrentUserService;
import com.routemin.RouteMinBackend.service.EmailService;
import com.routemin.RouteMinBackend.service.PaymentInvoiceService;
import com.routemin.RouteMinBackend.service.PaymentService;
import com.routemin.RouteMinBackend.service.PlanService;
import com.routemin.RouteMinBackend.service.SubscriptionService;
import com.routemin.RouteMinBackend.service.SubscriptionUsageService;
import com.routemin.RouteMinBackend.util.JasperReportGenerator;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

	private static final String CURRENCY = "INR";

	private static final BigDecimal GST_RATE = new BigDecimal("18");

	private static final BigDecimal GST_DIVISOR = new BigDecimal("118");

	
//	 * TOP-UP gives 20 extra credits according to your
	 
	private static final int TOP_UP_CREDITS = 20;

	private final PaymentRepository paymentRepository;

	private final PlanService planService;

	private final CurrentUserService currentUserService;
	private final EmailService emailService;
	private final SubscriptionService subscriptionService;
	private final AuditLogService auditLogService;

	private void createPaymentAuditLog(Payment payment) {

		ActionType actionType;

		String remarks;

		switch (payment.getPaymentType()) {

		case SUBSCRIPTION -> {

			actionType = ActionType.CREATED;

			remarks = "Premium subscription purchased successfully. " + "Payment ID: " + payment.getId() + ", Amount: ₹"
					+ payment.getAmount();
		}

		case TOP_UP -> {

			actionType = ActionType.CREATED;

			remarks = "TOP_UP purchased successfully. " + "Payment ID: " + payment.getId() + ", Amount: ₹"
					+ payment.getAmount() + ", Credits added: " + TOP_UP_CREDITS;
		}

		default -> {
			return;
		}
		}

		auditLogService.logActivity(payment.getUser().getRegId(), actionType, "Payment", payment.getId(), remarks);
	}

	private final SubscriptionUsageService subscriptionUsageService;

	
	private final PaymentInvoiceService paymentInvoiceService;
	private final JasperReportGenerator jasperReportGenerator;

	@Value("${razorpay.key.id}")
	private String razorpayKeyId;

	@Value("${razorpay.key.secret}")
	private String razorpayKeySecret;

//	 Existing report storage location.
	 
	 
	@Value("${report.storage.path}")
	private String reportStoragePath;

	// CREATE ORDER

	@Override
	@Transactional
	public CreatePaymentOrderResponse createOrder(CreatePaymentOrderRequest request) {

		Register user = currentUserService.getCurrentUser();

		PaymentType paymentType = request.getPaymentType();

		if (paymentType == null) {

			throw new IllegalArgumentException("Payment type is required");
		}

		return switch (paymentType) {

		case SUBSCRIPTION -> createPremiumOrder(user);

		case TOP_UP -> createTopUpOrder(user);
		};
	}


	// PREMIUM ORDER
	

	private CreatePaymentOrderResponse createPremiumOrder(Register user) {

		try {

			if (subscriptionService.getCurrentSubscription().getPlan().getPlanType() == PlanType.PREMIUM) {

				throw new IllegalStateException("User already has an active PREMIUM subscription");
			}

		} catch (IllegalStateException exception) {

			if ("User already has an active PREMIUM subscription".equals(exception.getMessage())) {

				throw exception;
			}
		}

		Plan premiumPlan = planService.getByType(PlanType.PREMIUM);

		validatePlanPrice(premiumPlan);

		return createRazorpayOrder(user, premiumPlan, PaymentType.SUBSCRIPTION);
	}

	// TOP-UP ORDER
	private CreatePaymentOrderResponse createTopUpOrder(Register user) {

		try {

			if (subscriptionService.getCurrentSubscription().getPlan().getPlanType() != PlanType.PREMIUM) {

				throw new IllegalStateException("TOP_UP is available only for PREMIUM users");
			}

		} catch (IllegalStateException exception) {

			if ("TOP_UP is available only for PREMIUM users".equals(exception.getMessage())) {

				throw exception;
			}

			throw new IllegalStateException("An active PREMIUM subscription is required for TOP_UP", exception);
		}

		Plan topUpPlan = planService.getByType(PlanType.TOP_UP);

		validatePlanPrice(topUpPlan);

		return createRazorpayOrder(user, topUpPlan, PaymentType.TOP_UP);
	}

	
	// CREATE RAZORPAY ORDER
	
	private CreatePaymentOrderResponse createRazorpayOrder(Register user, Plan plan, PaymentType paymentType) {

		BigDecimal amount = plan.getPrice().setScale(2, RoundingMode.HALF_UP);

		GstBreakup gstBreakup = calculateGst(user, amount);

		try {

			RazorpayClient razorpayClient = new RazorpayClient(razorpayKeyId, razorpayKeySecret);

			long amountInPaise = amount.movePointRight(2).longValueExact();

			String receipt = "RM_" + user.getRegId() + "_" + UUID.randomUUID();

			JSONObject orderRequest = new JSONObject();

			orderRequest.put("amount", amountInPaise);

			orderRequest.put("currency", CURRENCY);

			orderRequest.put("receipt", receipt);

			Order razorpayOrder = razorpayClient.orders.create(orderRequest);

			String razorpayOrderId = razorpayOrder.get("id");

			Payment payment = new Payment();

			payment.setUser(user);

			payment.setPlan(plan);

			payment.setPaymentType(paymentType);

			payment.setAmount(amount);

			payment.setGst(gstBreakup.gst());

			payment.setCgst(gstBreakup.cgst());

			payment.setSgst(gstBreakup.sgst());

			payment.setIgst(gstBreakup.igst());

			payment.setStatus(PaymentStatus.CREATED);

			payment.setRazorpayOrderId(razorpayOrderId);

			

			paymentRepository.save(payment);

			return new CreatePaymentOrderResponse(razorpayOrderId, razorpayKeyId, amount, CURRENCY,
					plan.getPlanType().name());

		} catch (Exception exception) {

			throw new IllegalStateException("Unable to create Razorpay payment order", exception);
		}
	}

	
	// VERIFY PAYMENT


	@Override
	@Transactional
	public PaymentResponse verifyPayment(PaymentVerificationRequest request) {

		Register currentUser = currentUserService.getCurrentUser();

		Payment payment = paymentRepository.findByOrderIdForUpdate(request.getRazorpayOrderId())
				.orElseThrow(() -> new IllegalArgumentException("Payment order not found"));

	
		// SECURITY CHECK
		

		if (!payment.getUser().getRegId().equals(currentUser.getRegId())) {

			throw new IllegalStateException("Payment does not belong to the current user");
		}

		

		if (payment.getStatus() == PaymentStatus.SUCCESS) {

			return toResponse(payment);
		}

		
		// PAYMENT STATUS CHECK
		
		if (payment.getStatus() != PaymentStatus.CREATED) {

			throw new IllegalStateException("Payment cannot be verified because it is not in CREATED status");
		}

		// REQUEST VALIDATION
		

		validateVerificationRequest(request);

	
		// RAZORPAY SIGNATURE VERIFICATION
		

		if (!verifyRazorpaySignature(request)) {

			payment.setStatus(PaymentStatus.FAILED);

			paymentRepository.save(payment);

			throw new IllegalArgumentException("Invalid Razorpay payment signature");
		}

		// STORE RAZORPAY PAYMENT DETAILS

		payment.setRazorpayPaymentId(request.getRazorpayPaymentId());

		payment.setRazorpaySignature(request.getRazorpaySignature());

		// PAYMENT DATE

		payment.setPaymentDate(LocalDateTime.now());

		
		// SET START / END DATE
		

		LocalDate startDate = LocalDate.now();

		payment.setStartDate(startDate);

		if (payment.getPaymentType() == PaymentType.SUBSCRIPTION) {

			payment.setEndDate(startDate.plusMonths(12).minusDays(1));

		} else if (payment.getPaymentType() == PaymentType.TOP_UP) {

			payment.setEndDate(startDate.plusMonths(1).minusDays(1));
		}

		
		// BUSINESS OPERATION
		

		switch (payment.getPaymentType()) {

		case SUBSCRIPTION -> activatePremium(payment);

		case TOP_UP -> addTopUpCredits(payment);

		default -> throw new IllegalStateException("Unsupported payment type: " + payment.getPaymentType());
		}

		// MARK PAYMENT SUCCESS

		payment.setStatus(PaymentStatus.SUCCESS);

		Payment savedPayment = paymentRepository.save(payment);

		createPaymentAuditLog(savedPayment);

		// GENERATE INVOICE ASYNC

//         * Therefore payment verification can return quickly.

		paymentInvoiceService.generateInvoice(savedPayment.getId());

		
		// RETURN SUCCESS RESPONSE
		
		return toResponse(savedPayment);
	}

	
	// RAZORPAY SIGNATURE
	
	private boolean verifyRazorpaySignature(PaymentVerificationRequest request) {

		try {

			JSONObject attributes = new JSONObject();

			attributes.put("razorpay_order_id", request.getRazorpayOrderId());

			attributes.put("razorpay_payment_id", request.getRazorpayPaymentId());

			attributes.put("razorpay_signature", request.getRazorpaySignature());

			return Utils.verifyPaymentSignature(attributes, razorpayKeySecret);

		} catch (Exception exception) {

			return false;
		}
	}

	
	// PREMIUM ACTIVATION


	private void activatePremium(Payment payment) {

		if (payment.getPlan().getPlanType() != PlanType.PREMIUM) {

			throw new IllegalStateException("Invalid PREMIUM payment plan");
		}

		subscriptionService.activatePremium(payment.getUser());
	}

	
	// TOP-UP
	
	private void addTopUpCredits(Payment payment) {

		if (payment.getPlan().getPlanType() != PlanType.TOP_UP) {

			throw new IllegalStateException("Invalid TOP_UP payment plan");
		}

		/*
		 * Your existing database/business design: TOP_UP = 20 credits.
		 */
		subscriptionUsageService.addTopUpCredits(TOP_UP_CREDITS);
	}

	
	// GST
	
	private GstBreakup calculateGst(Register user, BigDecimal amount) {

		BigDecimal gst = amount.multiply(GST_RATE).divide(GST_DIVISOR, 2, RoundingMode.HALF_UP);

		boolean telangana = user.getState() != null && user.getState().trim().equalsIgnoreCase("Telangana");

		if (telangana) {

			BigDecimal halfGst = gst.divide(BigDecimal.valueOf(2), 2, RoundingMode.HALF_UP);

			return new GstBreakup(gst, halfGst, halfGst, BigDecimal.ZERO);
		}

		return new GstBreakup(gst, BigDecimal.ZERO, BigDecimal.ZERO, gst);
	}

	
	// PLAN VALIDATION
	
	private void validatePlanPrice(Plan plan) {

		if (plan == null) {

			throw new IllegalStateException("Payment plan not found");
		}

		if (plan.getPrice() == null || plan.getPrice().compareTo(BigDecimal.ZERO) <= 0) {

			throw new IllegalStateException("Invalid price configured for plan: " + plan.getPlanType());
		}
	}

	
	// REQUEST VALIDATION
	
	private void validateVerificationRequest(PaymentVerificationRequest request) {

		if (request.getRazorpayOrderId() == null || request.getRazorpayOrderId().isBlank()) {

			throw new IllegalArgumentException("Razorpay order ID is required");
		}

		if (request.getRazorpayPaymentId() == null || request.getRazorpayPaymentId().isBlank()) {

			throw new IllegalArgumentException("Razorpay payment ID is required");
		}

		if (request.getRazorpaySignature() == null || request.getRazorpaySignature().isBlank()) {

			throw new IllegalArgumentException("Razorpay signature is required");
		}
	}

	
	// RESPONSE
	
	private PaymentResponse toResponse(Payment payment) {

		return new PaymentResponse(payment.getId(), payment.getPaymentType(), payment.getAmount(), payment.getGst(),
				payment.getCgst(), payment.getSgst(), payment.getIgst(), payment.getStatus(),
				payment.getRazorpayOrderId(), payment.getRazorpayPaymentId(), payment.getPaymentDate());
	}

	// ============================================================
	// GST VALUE OBJECT
	// ============================================================

	private record GstBreakup(BigDecimal gst, BigDecimal cgst, BigDecimal sgst, BigDecimal igst) {
	}

	
	// DOWNLOAD INVOICE	@Override
	@Transactional
	public byte[] downloadInvoice(Long paymentId) {

		Register currentUser = currentUserService.getCurrentUser();

		
		// FIND PAYMENT
		
		Payment payment = paymentRepository.findById(paymentId)
				.orElseThrow(() -> new IllegalArgumentException("Payment not found"));

				// SECURITY CHECK
	

		/*
		 * Only the user who made the payment can download the invoice.
		 */
		if (!payment.getUser().getRegId().equals(currentUser.getRegId())) {

			throw new IllegalStateException("You are not authorized to download this invoice");
		}

	
		// PAYMENT STATUS CHECK
	
		

		
		if (payment.getStatus() != PaymentStatus.SUCCESS) {

			throw new IllegalStateException("Invoice is available only for successful payments");
		}

		
		// INVOICE FILE
		
		

		
		// GET INVOICE PATH FROM DATABASE
		
		String invoicePathFromDb = payment.getInvoiceFilePath();
		Path invoicePath = (invoicePathFromDb != null && !invoicePathFromDb.isBlank()) ? Paths.get(invoicePathFromDb) : null;

		if (invoicePath == null || !Files.exists(invoicePath)) {
			System.out.println("Invoice file missing on disk. Regenerating on-the-fly for Payment ID: " + paymentId);
			try {
				byte[] invoicePdf = jasperReportGenerator.generatePaymentInvoice(payment);
				Path directory = Paths.get(reportStoragePath);
				if (!Files.exists(directory)) {
					Files.createDirectories(directory);
				}
				Path newInvoicePath = directory.resolve("RM-INV-" + payment.getId() + ".pdf");
				Files.write(newInvoicePath, invoicePdf);
				payment.setInvoiceFilePath(newInvoicePath.toAbsolutePath().toString());
				paymentRepository.save(payment);
				invoicePath = newInvoicePath;
			} catch (Exception e) {
				e.printStackTrace();
				throw new IllegalStateException("Invoice file was missing and regeneration failed", e);
			}
		}

		
		// READ PDF
		
		try {

			return Files.readAllBytes(invoicePath);

		} catch (Exception e) {

			throw new IllegalStateException("Unable to read invoice", e);
		}
	}

	
	// READ PDF
	

	@Override
	@Transactional(readOnly = true)
	public List<InvoiceResponseDto> getMyInvoices() {

		Register currentUser = currentUserService.getCurrentUser();

		return paymentRepository
				.findByUser_RegIdAndStatusOrderByPaymentDateDesc(currentUser.getRegId(), PaymentStatus.SUCCESS).stream()
				.map(payment -> new InvoiceResponseDto(payment.getId(), "RM-INV-" + payment.getId(),
						payment.getAmount(), payment.getGst(), payment.getCgst(), payment.getSgst(), payment.getIgst(),
						payment.getPaymentDate(), payment.getStartDate(), payment.getEndDate()))
				.toList();
	}

}