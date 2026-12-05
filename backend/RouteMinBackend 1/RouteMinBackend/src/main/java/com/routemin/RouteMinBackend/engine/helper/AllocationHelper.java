package com.routemin.RouteMinBackend.engine.helper;

import com.routemin.RouteMinBackend.engine.model.Allocation;
import com.routemin.RouteMinBackend.engine.model.InitialSolution;
import com.routemin.RouteMinBackend.engine.model.WorkingTransportationProblem;

import java.math.BigDecimal;
import java.util.List;

public interface AllocationHelper {

    BigDecimal calculateAllocationQuantity(
            WorkingTransportationProblem problem,
            int row,
            int column);

    Allocation buildAllocation(int row, int column, BigDecimal quantity);

    public Allocation allocate(WorkingTransportationProblem problem, int row, int column);

    BigDecimal calculateTotalCost(WorkingTransportationProblem problem, List<Allocation> allocations);

    InitialSolution buildInitialSolution(List<Allocation> allocations, BigDecimal totalCost);
}
