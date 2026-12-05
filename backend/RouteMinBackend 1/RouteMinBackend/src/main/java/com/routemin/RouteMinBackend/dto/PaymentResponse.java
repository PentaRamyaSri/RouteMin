package com.routemin.RouteMinBackend.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.routemin.RouteMinBackend.enums.PaymentStatus;
import com.routemin.RouteMinBackend.enums.PaymentType;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class PaymentResponse {

    private Long paymentId;

    private PaymentType paymentType;

    private BigDecimal amount;

    private BigDecimal gst;

    private BigDecimal cgst;

    private BigDecimal sgst;

    private BigDecimal igst;

    private PaymentStatus status;

    private String razorpayOrderId;

    private String razorpayPaymentId;

    private LocalDateTime paymentDate;
}