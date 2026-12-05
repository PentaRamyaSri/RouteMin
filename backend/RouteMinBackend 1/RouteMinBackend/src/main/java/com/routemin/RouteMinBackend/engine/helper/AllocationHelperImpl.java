package com.routemin.RouteMinBackend.engine.helper;

import com.routemin.RouteMinBackend.engine.model.Allocation;
import com.routemin.RouteMinBackend.engine.model.InitialSolution;
import com.routemin.RouteMinBackend.engine.model.WorkingTransportationProblem;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
public class AllocationHelperImpl implements AllocationHelper{

    @Override
    public BigDecimal calculateAllocationQuantity( WorkingTransportationProblem problem, int row, int column) {
        return problem.getSupply(row).min(problem.getDemand(column));
    }

    @Override
    public Allocation buildAllocation(int row, int column, BigDecimal quantity) {

        return Allocation.builder()
                .factoryIndex(row)
                .warehouseIndex(column)
                .quantity(quantity)
                .build();
    }

    @Override
    public Allocation allocate(WorkingTransportationProblem problem, int row, int column) {

        BigDecimal quantity = calculateAllocationQuantity(problem, row, column);
        problem.allocateQuantity(row, column, quantity);
        if (problem.isFactoryExhausted(row)) {
            problem.deactivateRow(row);
        }

        if (problem.isWarehouseExhausted(column)) {
            problem.deactivateColumn(column);
        }

        return buildAllocation(row, column, quantity);
    }


    @Override
    public BigDecimal calculateTotalCost(WorkingTransportationProblem problem, List<Allocation> allocations) {
        BigDecimal total = BigDecimal.ZERO;

        for (Allocation allocation : allocations) {
            BigDecimal cost = problem.getCost(allocation.getFactoryIndex(),
                    allocation.getWarehouseIndex());

            System.out.println(
                    "Cost lookup -> (" +
                            allocation.getFactoryIndex() + "," +
                            allocation.getWarehouseIndex() + ") = " + cost);
            total = total.add(cost.multiply(allocation.getQuantity())
            );
        }

        return total;
    }

    @Override
    public InitialSolution buildInitialSolution(List<Allocation> allocations, BigDecimal totalCost) {

        return InitialSolution.builder()
                .allocations(allocations)
                .totalCost(totalCost)
                .build();
    }
}
