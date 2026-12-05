package com.routemin.RouteMinBackend.dto;

import com.routemin.RouteMinBackend.enums.PaymentType;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreatePaymentOrderRequest {

    /*
     * Identifies what the user is purchasing.
     *
     * PREMIUM    -> Premium subscription
     * TOP_UP     -> Additional 20 credits
     */
    @NotNull(message = "Payment type is required")
    private PaymentType paymentType;
}