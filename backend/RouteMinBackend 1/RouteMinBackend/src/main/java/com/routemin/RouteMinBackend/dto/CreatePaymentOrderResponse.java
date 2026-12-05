package com.routemin.RouteMinBackend.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class CreatePaymentOrderResponse {

    private String orderId;

    private String keyId;

    private BigDecimal amount;

    private String currency;

    private String plan;
}