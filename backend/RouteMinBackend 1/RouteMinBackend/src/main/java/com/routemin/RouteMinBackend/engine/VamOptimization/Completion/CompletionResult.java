package com.routemin.RouteMinBackend.engine.VamOptimization.Completion;

import com.routemin.RouteMinBackend.engine.model.Allocation;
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
public class CompletionResult {

    /**
     * Was the allocation completed successfully?
     */
    private boolean completed;

    /**
     * Generated allocations.
     */
    private List<Allocation> allocations;

    /**
     * Transportation cost.
     */
    private BigDecimal totalCost;
}
