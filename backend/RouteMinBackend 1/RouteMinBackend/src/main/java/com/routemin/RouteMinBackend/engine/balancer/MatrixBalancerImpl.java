package com.routemin.RouteMinBackend.engine.balancer;

import com.routemin.RouteMinBackend.engine.model.TransportationProblem;
import com.routemin.RouteMinBackend.engine.util.OptimizationConstants;
import org.springframework.stereotype.Component;
import com.routemin.RouteMinBackend.engine.util.MatrixCopyUtil;
import com.routemin.RouteMinBackend.engine.util.MatrixExpansionUtil;

import java.math.BigDecimal;
import java.util.List;

@Component
public class MatrixBalancerImpl implements MatrixBalancer{

    @Override
    public TransportationProblem balance(TransportationProblem problem) {
        BigDecimal totalSupply = calculateTotalSupply(problem);
        BigDecimal totalDemand = calculateTotalDemand(problem);

        if (totalSupply.compareTo(totalDemand) == 0) {
            return problem;
        }

        if (totalSupply.compareTo(totalDemand) > 0) {
            return addDummyWarehouse(problem, totalSupply.subtract(totalDemand));
        }

        return addDummyFactory(problem, totalDemand.subtract(totalSupply));
    }

    private BigDecimal calculateTotalSupply(TransportationProblem problem) {
        BigDecimal total = BigDecimal.ZERO;
        for (BigDecimal value : problem.getSupply()) {
            total = total.add(value);
        }
        return total;
    }

    private BigDecimal calculateTotalDemand(TransportationProblem problem) {
        BigDecimal total = BigDecimal.ZERO;
        for (BigDecimal value : problem.getDemand()) {
            total = total.add(value);
        }
        return total;
    }

    private TransportationProblem addDummyWarehouse(
            TransportationProblem problem,
            BigDecimal extraDemand) {

        // Copy existing ids
        List<Long> factoryIds = MatrixCopyUtil.copyIds(problem.getFactoryIds());

        List<Long> warehouseIds = MatrixCopyUtil.copyIds(problem.getWarehouseIds());

        // Add dummy warehouse
        warehouseIds.add(OptimizationConstants.DUMMY_ID);

        // Copy supply (unchanged)
        BigDecimal[] supply = MatrixCopyUtil.copy(problem.getSupply());

        // Expand demand
        BigDecimal[] demand =
                MatrixExpansionUtil.expandBigDecimalArray(
                        problem.getDemand(),
                        extraDemand
                );

        // Expand cost matrix
        BigDecimal[][] costMatrix =
                MatrixExpansionUtil.expandWithColumn(
                        problem.getCostMatrix(),
                        BigDecimal.ZERO
                );

        // Expand restricted matrix
        boolean[][] restrictedRoutes =
                MatrixExpansionUtil.expandWithColumn(
                        problem.getRestrictedRoutes()
                );

        return TransportationProblem.builder()
                .factoryIds(factoryIds)
                .warehouseIds(warehouseIds)
                .supply(supply)
                .demand(demand)
                .costMatrix(costMatrix)
                .restrictedRoutes(restrictedRoutes)
                .build();
    }

    private TransportationProblem addDummyFactory(
            TransportationProblem problem,
            BigDecimal extraSupply) {

        // Copy existing ids
        List<Long> factoryIds = MatrixCopyUtil.copyIds(problem.getFactoryIds());

        List<Long> warehouseIds = MatrixCopyUtil.copyIds(problem.getWarehouseIds());

        // Add dummy factory
        factoryIds.add(OptimizationConstants.DUMMY_ID);

        // Expand supply
        BigDecimal[] supply =
                MatrixExpansionUtil.expandBigDecimalArray(
                        problem.getSupply(),
                        extraSupply
                );

        // Copy demand (unchanged)
        BigDecimal[] demand =
                MatrixCopyUtil.copy(problem.getDemand());

        // Expand cost matrix
        BigDecimal[][] costMatrix =
                MatrixExpansionUtil.expandWithRow(
                        problem.getCostMatrix(),
                        BigDecimal.ZERO
                );

        // Expand restricted matrix
        boolean[][] restrictedRoutes =
                MatrixExpansionUtil.expandWithRow(
                        problem.getRestrictedRoutes()

                );

        return TransportationProblem.builder()
                .factoryIds(factoryIds)
                .warehouseIds(warehouseIds)
                .supply(supply)
                .demand(demand)
                .costMatrix(costMatrix)
                .restrictedRoutes(restrictedRoutes)
                .build();
    }
}
