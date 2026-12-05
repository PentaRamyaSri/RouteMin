package com.routemin.RouteMinBackend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.routemin.RouteMinBackend.dto.CreatePaymentOrderRequest;
import com.routemin.RouteMinBackend.dto.CreatePaymentOrderResponse;
import com.routemin.RouteMinBackend.dto.InvoiceResponseDto;
import com.routemin.RouteMinBackend.dto.PaymentResponse;
import com.routemin.RouteMinBackend.dto.PaymentVerificationRequest;
import com.routemin.RouteMinBackend.service.PaymentService;

import java.util.List;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
@Validated
public class PaymentController {

    private final PaymentService paymentService;

    
//     * Creates a Razorpay order.
     
   
    @PostMapping("/order")
    public ResponseEntity<CreatePaymentOrderResponse> createOrder(
            @Valid @RequestBody CreatePaymentOrderRequest request) {

        return ResponseEntity.ok(
                paymentService.createOrder(request)
        );
    }

  
    @PostMapping("/verify")
    public ResponseEntity<PaymentResponse> verifyPayment(
            @Valid @RequestBody PaymentVerificationRequest request) {

        return ResponseEntity.ok(
                paymentService.verifyPayment(request)
        );
    }
    @GetMapping("/invoices/{paymentId}/download")
    public ResponseEntity<byte[]> downloadInvoice(
            @PathVariable Long paymentId) {

        byte[] invoicePdf =
                paymentService.downloadInvoice(paymentId);

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=RM-INV-" + paymentId + ".pdf"
                )
                .contentType(MediaType.APPLICATION_PDF)
                .body(invoicePdf);
    }
    @GetMapping("/invoices")
    public ResponseEntity<List<InvoiceResponseDto>> getMyInvoices() {

        return ResponseEntity.ok(
                paymentService.getMyInvoices()
        );
    }
}