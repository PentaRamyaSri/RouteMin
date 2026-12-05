package com.routemin.RouteMinBackend.engine.algorithm.nwcr;

import com.routemin.RouteMinBackend.engine.helper.AllocationHelper;
import com.routemin.RouteMinBackend.engine.model.Allocation;
import com.routemin.RouteMinBackend.engine.model.WorkingTransportationProblem;
import com.routemin.RouteMinBackend.engine.strategy.AbstractInitialSolutionAlgorithm;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component

public class NorthWestCornerAlgorithm extends AbstractInitialSolutionAlgorithm {

    public NorthWestCornerAlgorithm(
            AllocationHelper allocationHelper) {

        super(allocationHelper);
    }


    @Override
    protected List<Allocation> performAllocation(WorkingTransportationProblem problem) {
        List<Allocation> allocations = new ArrayList<>();

        int row = 0;
        int column = 0;

        while (row < problem.getFactoryCount() && column < problem.getWarehouseCount()) {
            allocations.add(allocationHelper.allocate(problem, row, column));

            if(problem.isFactoryExhausted(row) && problem.isWarehouseExhausted(column)) {
                // TODO Handle degeneracy (ε allocation)
               // before implementing MODI.
                row++;
                column++;
            } else if (problem.isFactoryExhausted(row)) {
                row++;
            } else {
                column++;
            }
        }
        return allocations;

    }

}
