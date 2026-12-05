package com.routemin.RouteMinBackend.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class InvoiceResponseDto {

    private Long paymentId;

    private String invoiceNumber;

    private BigDecimal amount;

    private BigDecimal gst;

    private BigDecimal cgst;

    private BigDecimal sgst;

    private BigDecimal igst;

    private LocalDateTime paymentDate;

    private LocalDate startDate;

    private LocalDate endDate;
}