package com.routemin.RouteMinBackend.dto.request;


import com.routemin.RouteMinBackend.enums.AlgorithmType;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.Getter;

import java.util.List;

@Data
@Getter
public class GenerateOptimizationRequest {

    @NotBlank(message = "Run Name is required")
    private String runName;

    @NotNull(message = "Algorithm is required")
    private AlgorithmType algorithm;

    @NotEmpty(message = "At least one factory is required")
    private List<@Valid FactorySupplyRequest> factories;

    @NotEmpty(message = "At least one warehouse is required")
    private List<@Valid WarehouseDemandRequest> warehouses;

    @NotEmpty(message = "At least one route is required")
    private List<@Valid RouteCostRequest> routes;
}
