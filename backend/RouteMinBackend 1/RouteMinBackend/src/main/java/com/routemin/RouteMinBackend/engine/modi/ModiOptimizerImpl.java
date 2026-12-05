package com.routemin.RouteMinBackend.engine.modi;


import com.routemin.RouteMinBackend.engine.model.Allocation;
import com.routemin.RouteMinBackend.engine.model.InitialSolution;
import com.routemin.RouteMinBackend.engine.model.WorkingTransportationProblem;
import com.routemin.RouteMinBackend.engine.modi.model.OpportunityCost;
import com.routemin.RouteMinBackend.engine.modi.model.OpportunityCostMatrix;
import com.routemin.RouteMinBackend.engine.modi.model.PotentialResult;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class ModiOptimizerImpl implements ModiOptimizer{

    private final PotentialCalculator potentialCalculator;

    private final OpportunityCostCalculator opportunityCostCalculator;

    private final OptimalityChecker optimalityChecker;

    private final EnteringCellSelector enteringCellSelector;

    private final AllocationAdjuster allocationAdjuster;

    private static final int MAX_ITERATIONS = 100;

    @Override
    public InitialSolution optimize(InitialSolution initialSolution, WorkingTransportationProblem problem) {

        InitialSolution currentSolution = initialSolution;

        if (currentSolution.getTotalCost() == null) {

            currentSolution = InitialSolution.builder()
                    .allocations(currentSolution.getAllocations())
                    .totalCost(calculateTotalCost(currentSolution, problem))
                    .build();
        }

        for (int iteration = 0; iteration < MAX_ITERATIONS; iteration++) {
             // Step 1 : Calculate U and V potentials

            PotentialResult potentials =
                    potentialCalculator.calculate(currentSolution, problem);

             // Step 2 : Calculate opportunity costs
            OpportunityCostMatrix opportunityCostMatrix =
                    opportunityCostCalculator.calculate(currentSolution, problem, potentials);

             // Step 3 : Check optimality
            if (optimalityChecker.isOptimal(opportunityCostMatrix)) {
                return currentSolution;
            }
             // Step 4 : Select entering cell
            OpportunityCost enteringCell =
                    enteringCellSelector.select(
                            opportunityCostMatrix);


             // Step 5 : Adjust allocations

            InitialSolution adjustedSolution =
                    allocationAdjuster.adjust(
                            currentSolution,
                            enteringCell.getCell());

            BigDecimal totalCost =
                    calculateTotalCost(
                            adjustedSolution,
                            problem);

            currentSolution =
                    InitialSolution.builder()
                            .allocations(adjustedSolution.getAllocations())
                            .totalCost(totalCost)
                            .build();
        }
        throw new IllegalStateException(
                "MODI failed to converge.");
    }

    private BigDecimal calculateTotalCost(
            InitialSolution solution,
            WorkingTransportationProblem problem) {

        BigDecimal total = BigDecimal.ZERO;

        for (Allocation allocation : solution.getAllocations()) {

            BigDecimal cost = problem.getCost(
                    allocation.getFactoryIndex(),
                    allocation.getWarehouseIndex());

            total = total.add(
                    cost.multiply(allocation.getQuantity()));
        }

        return total;
    }

}
