package com.routemin.RouteMinBackend.dto.response;

import com.routemin.RouteMinBackend.enums.AlgorithmType;
import com.routemin.RouteMinBackend.enums.OptimizationStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class OptimizationDetailsResponse {

    private Long optimizationRunId;

    private String runName;

    private AlgorithmType algorithm;

    private BigDecimal initialCost;

    private BigDecimal optimizedCost;

    private BigDecimal totalSavings;

    private Long executionTimeMs;

    private OptimizationStatus status;

    private LocalDateTime createdAt;

    private List<AllocationDetailsResponse> allocations;
}
