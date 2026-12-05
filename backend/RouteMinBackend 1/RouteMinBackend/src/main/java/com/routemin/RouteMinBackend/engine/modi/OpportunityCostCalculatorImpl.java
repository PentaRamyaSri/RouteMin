package com.routemin.RouteMinBackend.engine.modi;

import com.routemin.RouteMinBackend.engine.model.Allocation;
import com.routemin.RouteMinBackend.engine.model.Cell;
import com.routemin.RouteMinBackend.engine.model.InitialSolution;
import com.routemin.RouteMinBackend.engine.model.WorkingTransportationProblem;
import com.routemin.RouteMinBackend.engine.modi.model.OpportunityCost;
import com.routemin.RouteMinBackend.engine.modi.model.OpportunityCostMatrix;
import com.routemin.RouteMinBackend.engine.modi.model.PotentialResult;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class OpportunityCostCalculatorImpl implements OpportunityCostCalculator{

    @Override
    public OpportunityCostMatrix calculate(InitialSolution solution, WorkingTransportationProblem problem, PotentialResult potentials) {
        List<OpportunityCost> costs = new ArrayList<>();

        for (int row = 0; row < problem.getFactoryCount(); row++) {

            for (int column = 0; column < problem.getWarehouseCount(); column++) {

                if (isAllocated(solution, row, column)) {
                    continue;
                }

                BigDecimal cost = problem.getCost(row, column);
                BigDecimal opportunityCost = cost.subtract(potentials.getUPotentials()[row]
                                        .add(potentials.getVPotentials()[column]));

                costs.add(OpportunityCost.builder().cell(Cell.builder().row(row).column(column).build())
                                .value(opportunityCost).build());
            }
        }

        return OpportunityCostMatrix.builder()
                .opportunityCosts(costs)
                .build();
    }

    private boolean isAllocated(InitialSolution solution, int row, int column) {

        for (Allocation allocation : solution.getAllocations()) {
            if (allocation.getFactoryIndex() == row
                    && allocation.getWarehouseIndex() == column) {
                return true;
            }
        }
        return false;
    }
}
