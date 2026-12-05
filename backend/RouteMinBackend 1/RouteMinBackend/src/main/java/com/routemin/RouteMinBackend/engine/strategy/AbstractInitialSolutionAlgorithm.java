package com.routemin.RouteMinBackend.engine.strategy;

import com.routemin.RouteMinBackend.engine.helper.AllocationHelper;
import com.routemin.RouteMinBackend.engine.model.*;


import java.math.BigDecimal;
import java.util.List;

public abstract class AbstractInitialSolutionAlgorithm implements OptimizationAlgorithm{

    protected final AllocationHelper allocationHelper;


    protected AbstractInitialSolutionAlgorithm(AllocationHelper allocationHelper) {

        this.allocationHelper = allocationHelper;
    }

    @Override
    public InitialSolution solve(WorkingTransportationProblem problem) {

        List<Allocation> allocations = performAllocation(problem);
        BigDecimal totalCost = allocationHelper.calculateTotalCost(problem, allocations);
        return allocationHelper.buildInitialSolution(allocations, totalCost);
    }

    protected abstract List<Allocation> performAllocation(WorkingTransportationProblem problem);

    protected void deactivateCompletedRoutes(WorkingTransportationProblem problem, Cell cell) {
        if (problem.isFactoryExhausted(cell.getRow())) {
            problem.deactivateRow(cell.getRow());
        }

        if (problem.isWarehouseExhausted(cell.getColumn())) {
            problem.deactivateColumn(cell.getColumn());
        }
    }

    protected boolean isFinished(WorkingTransportationProblem problem) {
        for (int row = 0; row < problem.getFactoryCount(); row++) {
            if (!problem.isFactoryExhausted(row)) {
                return false;
            }
        }

        for (int column = 0; column < problem.getWarehouseCount(); column++) {
            if (!problem.isWarehouseExhausted(column)) {
                return false;
            }
        }
        return true;
    }


}
