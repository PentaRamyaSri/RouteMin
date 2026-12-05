package com.routemin.RouteMinBackend.dto.request;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class FactorySupplyRequest {

    @NotNull
    private Long factoryId;

    @NotNull
    @DecimalMin("0.0")
    private BigDecimal supply;
}
