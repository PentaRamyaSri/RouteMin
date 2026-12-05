package com.routemin.RouteMinBackend.engine.VamOptimization.simulation;

import com.routemin.RouteMinBackend.engine.model.Allocation;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.routemin.RouteMinBackend.engine.model.Cell;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SimulationResult {
    /**
     * Candidate being evaluated.
     */
    private Cell candidate;

    /**
     * Was the simulation successful?
     */
    private SimulationStatus status;

    /**
     * Total transportation cost.
     */
    private BigDecimal totalCost;

    /**
     * Allocations generated during simulation.
     */
    private List<Allocation> allocations;
}
