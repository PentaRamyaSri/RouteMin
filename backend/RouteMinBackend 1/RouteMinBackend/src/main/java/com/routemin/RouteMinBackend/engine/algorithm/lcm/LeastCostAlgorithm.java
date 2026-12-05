package com.routemin.RouteMinBackend.engine.algorithm.lcm;

import com.routemin.RouteMinBackend.engine.helper.AllocationHelper;
import com.routemin.RouteMinBackend.engine.model.*;
import com.routemin.RouteMinBackend.engine.strategy.AbstractInitialSolutionAlgorithm;
import com.routemin.RouteMinBackend.engine.util.OptimizationConstants;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Component
public class LeastCostAlgorithm extends AbstractInitialSolutionAlgorithm {

    public LeastCostAlgorithm(AllocationHelper allocationHelper) {
        super(allocationHelper);
    }


    @Override
    protected List<Allocation> performAllocation(WorkingTransportationProblem problem) {

        List<Allocation> allocations = new ArrayList<>();
        while (!isFinished(problem)) {
            Cell cell = findLeastCostCell(problem);
            if (cell == null) {
                break;
            }
            allocations.add(allocationHelper.allocate(problem, cell.getRow(), cell.getColumn()));
            deactivateCompletedRoutes(problem, cell);
        }

        return allocations;
    }




    private Cell findLeastCostCell(WorkingTransportationProblem problem) {

        BigDecimal lowestCost = OptimizationConstants.INFINITE_COST;
        Cell selectedCell = null;
//        ActiveMatrix activeMatrix = problem.getActiveMatrix();
        for (int row = 0; row < problem.getFactoryCount(); row++) {
            if (!problem.isRowActive(row)) {
                continue;
            }
            for (int column = 0; column < problem.getWarehouseCount(); column++) {
                if (!problem.isColumnActive(column)) {
                    continue;
                }

                BigDecimal currentCost = problem.getCost(row, column);
                if (currentCost.compareTo(lowestCost) < 0) {
                    lowestCost = currentCost;
                    selectedCell = Cell.of(row, column);
                }
            }
        }

        return selectedCell;
    }
}
