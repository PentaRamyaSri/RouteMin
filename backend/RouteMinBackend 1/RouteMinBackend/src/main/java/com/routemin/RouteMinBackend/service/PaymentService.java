package com.routemin.RouteMinBackend.service;

import java.util.List;

import com.routemin.RouteMinBackend.dto.CreatePaymentOrderRequest;
import com.routemin.RouteMinBackend.dto.CreatePaymentOrderResponse;

import com.routemin.RouteMinBackend.dto.InvoiceResponseDto;
import com.routemin.RouteMinBackend.dto.PaymentResponse;
import com.routemin.RouteMinBackend.dto.PaymentVerificationRequest;

public interface PaymentService {

   
    CreatePaymentOrderResponse createOrder(
            CreatePaymentOrderRequest request
    );

  
    PaymentResponse verifyPayment(
            PaymentVerificationRequest request
    );
    List<InvoiceResponseDto> getMyInvoices();

    byte[] downloadInvoice(Long paymentId);
}