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
public class InitialSolution {

    private List<Allocation> allocations;
    private BigDecimal totalCost;
}
