package com.routemin.RouteMinBackend.serviceImpl;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.routemin.RouteMinBackend.entity.Payment;
import com.routemin.RouteMinBackend.enums.PaymentType;
import com.routemin.RouteMinBackend.repository.PaymentRepository;
import com.routemin.RouteMinBackend.service.EmailService;
import com.routemin.RouteMinBackend.service.PaymentInvoiceService;
import com.routemin.RouteMinBackend.util.JasperReportGenerator;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PaymentInvoiceServiceImpl
        implements PaymentInvoiceService {

    private final JasperReportGenerator jasperReportGenerator;
    private final EmailService emailService;
    private final PaymentRepository paymentRepository;
    @Value("${report.storage.path}")
    private String reportStoragePath;
    
    @Override
    @Transactional
    public void generateInvoice(Long paymentId) {

        try {

            Payment payment = paymentRepository.findById(paymentId)
                    .orElseThrow(() ->
                            new IllegalArgumentException(
                                    "Payment not found: " + paymentId
                            ));

            System.out.println(
                    "========== INVOICE GENERATION START =========="
            );

            System.out.println(
                    "Payment ID: " + payment.getId()
            );

            byte[] invoicePdf =
                    jasperReportGenerator.generatePaymentInvoice(payment);

            Path directory =
                    Paths.get(reportStoragePath);

            Files.createDirectories(directory);

            Path invoicePath =
                    directory.resolve(
                            "RM-INV-" + payment.getId() + ".pdf"
                    );

            Files.write(invoicePath, invoicePdf);

            payment.setInvoiceFilePath(
                    invoicePath.toAbsolutePath().toString()
            );

            paymentRepository.save(payment);

            if (payment.getPaymentType() == PaymentType.SUBSCRIPTION) {

                emailService.sendSubscriptionPurchaseEmail(
                        payment.getUser().getEmail(),
                        payment.getUser().getFullName(),
                        payment.getAmount(),
                        payment.getStartDate(),
                        payment.getEndDate(),
                        payment.getId(),
                        invoicePdf
                );

            } else if (payment.getPaymentType() == PaymentType.TOP_UP) {

                emailService.sendTopUpPurchaseEmail(
                        payment.getUser().getEmail(),
                        payment.getUser().getFullName(),
                        payment.getAmount(),
                        20,
                        payment.getId(),
                        invoicePdf
                );
            }

            System.out.println(
                    "Invoice path saved to DB: "
                            + payment.getInvoiceFilePath()
            );

            System.out.println(
                    "========== INVOICE GENERATION END =========="
            );

        } catch (Exception e) {

            e.printStackTrace();

            throw new IllegalStateException(
                    "Failed to generate invoice for payment "
                            + paymentId,
                    e
            );
        }
    }
}