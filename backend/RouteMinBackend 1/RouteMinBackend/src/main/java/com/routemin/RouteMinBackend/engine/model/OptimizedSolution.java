package com.routemin.RouteMinBackend.engine.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OptimizedSolution {
    private List<Allocation> allocations;
    private BigDecimal optimizedCost;
    private BigDecimal totalSavings;
    private long executionTimeMs;

}
