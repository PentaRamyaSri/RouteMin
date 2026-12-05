package com.routemin.RouteMinBackend.engine.VamOptimization.VamStep;

import com.routemin.RouteMinBackend.engine.evaluator.CandidateEvaluator;
import com.routemin.RouteMinBackend.engine.helper.AllocationHelper;
import com.routemin.RouteMinBackend.engine.model.Allocation;
import com.routemin.RouteMinBackend.engine.model.Cell;
import com.routemin.RouteMinBackend.engine.model.Penalty;
import com.routemin.RouteMinBackend.engine.model.WorkingTransportationProblem;
import com.routemin.RouteMinBackend.engine.util.OptimizationConstants;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NormalVamStepExecutorImpl implements NormalVamStepExecutor {
    private final CandidateEvaluator candidateEvaluator;
    private final AllocationHelper allocationHelper;


    @Override
    public Allocation execute(WorkingTransportationProblem problem){

        System.out.println(Arrays.toString(problem.getRemainingSupply()));
        System.out.println(Arrays.toString(problem.getRemainingDemand()));
        System.out.println(Arrays.toString(problem.getActiveRows()));
        System.out.println(Arrays.toString(problem.getActiveColumns()));

        Penalty penalty = calculateHighestPenalty(problem);
        if (penalty == null)
            return null;

        List<Cell> candidates = findCandidateCells(problem, penalty);

        if (candidates.isEmpty())
            return null;

        Cell selectedCell = candidateEvaluator.selectBestCandidate(problem, candidates);
        if (selectedCell == null)
            return null;

        return allocationHelper.allocate(
                problem,
                selectedCell.getRow(),
                selectedCell.getColumn());
    }

    private BigDecimal calculateRowPenalty(
            WorkingTransportationProblem problem,
            int row) {

        BigDecimal smallest = null;
        BigDecimal secondSmallest = null;

        int validRouteCount = 0;

        for (int column = 0; column < problem.getWarehouseCount(); column++) {

            if (!problem.isColumnActive(column)) {
                continue;
            }

            System.out.println("Row " + row + " -> Column " + column + " ActiveColumn=" + problem.isColumnActive(column));

            BigDecimal currentCost = problem.getCost(row, column);

            System.out.println("Cost = " + currentCost);

            // Ignore restricted routes
            if (currentCost.compareTo(OptimizationConstants.INFINITE_COST) == 0) {
                continue;
            }

            validRouteCount++;

            if (smallest == null || currentCost.compareTo(smallest) < 0) {

                secondSmallest = smallest;
                smallest = currentCost;

            } else if (secondSmallest == null
                    || currentCost.compareTo(secondSmallest) < 0) {

                secondSmallest = currentCost;
            }
        }

        // No feasible route exists
        if (validRouteCount == 0) {
            return null;
        }

        // Only one feasible route exists
        if (validRouteCount == 1) {
            return OptimizationConstants.INFINITE_COST;
        }

        return secondSmallest.subtract(smallest);
    }

    private BigDecimal calculateColumnPenalty(
            WorkingTransportationProblem problem,
            int column) {

        BigDecimal smallest = null;
        BigDecimal secondSmallest = null;

        int validRouteCount = 0;

        for (int row = 0; row < problem.getFactoryCount(); row++) {

            if (!problem.isRowActive(row)) {
                continue;
            }
            System.out.println("Column " + column + " -> Row " + row + " ActiveRow=" + problem.isRowActive(row));
            BigDecimal currentCost = problem.getCost(row, column);
            System.out.println("Cost = " + currentCost);

            if (currentCost.compareTo(
                    OptimizationConstants.INFINITE_COST) == 0) {
                continue;
            }

            validRouteCount++;

            if (smallest == null || currentCost.compareTo(smallest) < 0) {

                secondSmallest = smallest;
                smallest = currentCost;

            } else if (secondSmallest == null
                    || currentCost.compareTo(secondSmallest) < 0) {

                secondSmallest = currentCost;
            }
        }

        if (validRouteCount == 0) {
            return null;
        }

        if (validRouteCount == 1) {
            return OptimizationConstants.INFINITE_COST;
        }

        return secondSmallest.subtract(smallest);
    }

    private Penalty calculateHighestPenalty(WorkingTransportationProblem problem) {

        Penalty highestPenalty = null;

        // Check active rows
        for (int row = 0; row < problem.getFactoryCount(); row++) {

            if (!problem.isRowActive(row)) {
                continue;
            }

            BigDecimal penaltyValue =
                    calculateRowPenalty(problem, row);

            if (penaltyValue == null) {
                continue;
            }

            Penalty currentPenalty =
                    createPenalty(true, row, penaltyValue);

            if (highestPenalty == null
                    || currentPenalty.getValue()
                    .compareTo(highestPenalty.getValue()) > 0) {

                highestPenalty = currentPenalty;
            }
        }

        // Check active columns
        for (int column = 0; column < problem.getWarehouseCount(); column++) {

            if (!problem.isColumnActive(column)) {
                continue;
            }

            BigDecimal penaltyValue =
                    calculateColumnPenalty(problem, column);

            if (penaltyValue == null) {
                continue;
            }

            Penalty currentPenalty =
                    createPenalty(false, column, penaltyValue);

            if (highestPenalty == null
                    || currentPenalty.getValue()
                    .compareTo(highestPenalty.getValue()) > 0) {

                highestPenalty = currentPenalty;
            }
        }

        if (highestPenalty == null) {

            System.out.println("========== FAILED STATE ==========");

            System.out.println(Arrays.toString(problem.getRemainingSupply()));
            System.out.println(Arrays.toString(problem.getRemainingDemand()));
            System.out.println(Arrays.toString(problem.getActiveRows()));
            System.out.println(Arrays.toString(problem.getActiveColumns()));

            for (int row = 0; row < problem.getFactoryCount(); row++) {

                if (!problem.isRowActive(row)) {
                    continue;
                }

                for (int column = 0; column < problem.getWarehouseCount(); column++) {

                    if (!problem.isColumnActive(column)) {
                        continue;
                    }

                    System.out.println(
                            "Cell(" + row + "," + column + ") = "
                                    + problem.getCost(row, column)
                    );
                }
            }

            System.out.println("==============================");
        }


        return highestPenalty;
    }

    private Penalty createPenalty(boolean rowPenalty, int index, BigDecimal value) {

        return Penalty.builder()
                .rowPenalty(rowPenalty)
                .index(index)
                .value(value)
                .build();
    }

    private List<Cell> findCandidateCells(
            WorkingTransportationProblem problem,
            Penalty penalty) {

        List<Cell> candidates = new ArrayList<>();

        BigDecimal minimumCost = OptimizationConstants.INFINITE_COST;

        if (penalty.isRowPenalty()) {

            int row = penalty.getIndex();

            // Find minimum cost
            for (int column = 0; column < problem.getWarehouseCount(); column++) {

                if (!problem.isColumnActive(column)) {
                    continue;
                }

                BigDecimal currentCost = problem.getCost(row, column);

                if (currentCost.compareTo(OptimizationConstants.INFINITE_COST) == 0) {
                    continue;
                }

                if (currentCost.compareTo(minimumCost) < 0) {
                    minimumCost = currentCost;
                }
            }

            // Collect every cell having minimum cost
            for (int column = 0; column < problem.getWarehouseCount(); column++) {

                if (!problem.isColumnActive(column)) {
                    continue;
                }

                BigDecimal currentCost = problem.getCost(row, column);

                if (currentCost.compareTo(
                        OptimizationConstants.INFINITE_COST) == 0) {
                    continue;
                }

                if (currentCost.compareTo(minimumCost) == 0) {
                    candidates.add(new Cell(row, column));
                }
            }

        } else {

            int column = penalty.getIndex();

            // Find minimum cost
            for (int row = 0; row < problem.getFactoryCount(); row++) {

                if (!problem.isRowActive(row)) {
                    continue;
                }

                BigDecimal currentCost = problem.getCost(row, column);

                if (currentCost.compareTo(OptimizationConstants.INFINITE_COST) == 0) {
                    continue;
                }

                if (currentCost.compareTo(minimumCost) < 0) {
                    minimumCost = currentCost;
                }
            }

            // Collect every minimum cost cell
            for (int row = 0; row < problem.getFactoryCount(); row++) {

                if (!problem.isRowActive(row)) {
                    continue;
                }

                BigDecimal currentCost = problem.getCost(row, column);

                if (currentCost.compareTo(
                        OptimizationConstants.INFINITE_COST) == 0) {
                    continue;
                }

                if (currentCost.compareTo(minimumCost) == 0) {
                    candidates.add(new Cell(row, column));
                }
            }
        }

        return candidates;
    }
}
