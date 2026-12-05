package com.routemin.RouteMinBackend.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class RouteCostRequest {

    @NotNull
    private Long factoryId;

    @NotNull
    private Long warehouseId;

    @DecimalMin("0.0")
    private BigDecimal costPerUnit;

    @NotNull
    private Boolean restricted = false;
}
