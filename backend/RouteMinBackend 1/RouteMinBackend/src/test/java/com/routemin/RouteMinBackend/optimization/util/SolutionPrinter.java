package com.routemin.RouteMinBackend.optimization.util;


import java.math.BigDecimal;

import com.routemin.RouteMinBackend.engine.model.Allocation;
import com.routemin.RouteMinBackend.engine.model.InitialSolution;
import com.routemin.RouteMinBackend.engine.model.TransportationProblem;
import com.routemin.RouteMinBackend.engine.util.OptimizationConstants;

public final class SolutionPrinter {

    private SolutionPrinter() {
    }

    public static void print(String algorithm, TransportationProblem problem, InitialSolution solution) {

        printHeader(algorithm);

        printProblemSummary(problem);

        printCostMatrix(problem);

        printAllocationMatrix(problem, solution);

        printTotalCost(solution);

        printFooter();
    }

    private static void printHeader(String algorithm) {
        System.out.println();
        System.out.println("==============================================================");
        System.out.println("Algorithm : " + algorithm);
        System.out.println("==============================================================");
    }

    private static void printFooter() {
        System.out.println("==============================================================");
        System.out.println();
    }

    private static void printProblemSummary(TransportationProblem problem) {

        System.out.println("Problem Summary");
        System.out.println("----------------------------------------------");

        System.out.printf("Factories   : %d%n", problem.getFactoryCount());
        System.out.printf("Warehouses  : %d%n", problem.getWarehouseCount());

        System.out.printf("Total Supply : %s%n", calculateTotal(problem.getSupply()));
        System.out.printf("Total Demand : %s%n", calculateTotal(problem.getDemand()));

        System.out.println();
    }

    private static void printCostMatrix(TransportationProblem problem) {

        System.out.println("Original Transportation Cost Matrix");
        System.out.println();

        System.out.printf("%10s", "");

        for (Long warehouseId : problem.getWarehouseIds()) {

            if (warehouseId == OptimizationConstants.DUMMY_ID) {
                System.out.printf("%10s", "DUMMY");
            } else {
                System.out.printf("%10s", "W" + warehouseId);
            }
        }

        System.out.println();

        BigDecimal[][] matrix = problem.getCostMatrix();

        for (int row = 0; row < problem.getFactoryCount(); row++) {

            Long factoryId = problem.getFactoryIds().get(row);

            if (factoryId == OptimizationConstants.DUMMY_ID) {
                System.out.printf("%10s", "DUMMY");
            } else {
                System.out.printf("%10s", "F" + factoryId);
            }

            for (int column = 0;
                 column < problem.getWarehouseCount();
                 column++) {

                BigDecimal cost = matrix[row][column];

                if (cost.compareTo(OptimizationConstants.INFINITE_COST) >= 0) {
                    System.out.printf("%10s", "INF");
                } else {
                    System.out.printf("%10s", cost);
                }
            }

            System.out.println();
        }

        System.out.println();
    }

    private static void printAllocationMatrix(TransportationProblem problem, InitialSolution solution) {

        BigDecimal[][] allocationMatrix = new BigDecimal[problem.getFactoryCount()][problem.getWarehouseCount()];

        for (Allocation allocation : solution.getAllocations()) {

            allocationMatrix
                    [allocation.getFactoryIndex()]
                    [allocation.getWarehouseIndex()]
                    = allocation.getQuantity();
        }

        System.out.println("Allocation Matrix");
        System.out.println();

        System.out.printf("%10s", "");

        for (Long warehouseId : problem.getWarehouseIds()) {

            if (warehouseId == OptimizationConstants.DUMMY_ID) {
                System.out.printf("%10s", "DUMMY");
            } else {
                System.out.printf("%10s", "W" + warehouseId);
            }
        }

        System.out.println();

        for (int row = 0; row < problem.getFactoryCount(); row++) {

            Long factoryId = problem.getFactoryIds().get(row);

            if (factoryId == OptimizationConstants.DUMMY_ID) {
                System.out.printf("%10s", "DUMMY");
            } else {
                System.out.printf("%10s", "F" + factoryId);
            }

            for (int column = 0;
                 column < problem.getWarehouseCount();
                 column++) {

                BigDecimal quantity =
                        allocationMatrix[row][column];

                if (quantity == null) {
                    System.out.printf("%10s", "-");
                } else {
                    System.out.printf("%10s", quantity);
                }
            }

            System.out.println();
        }

        System.out.println();
    }

    private static void printTotalCost(InitialSolution solution) {

        System.out.println();
        System.out.println("----------------------------------------------");
        System.out.println("Total Transportation Cost : "
                + solution.getTotalCost());
        System.out.println("----------------------------------------------");
    }

    private static BigDecimal calculateTotal(BigDecimal[] values) {

        BigDecimal total = BigDecimal.ZERO;

        for (BigDecimal value : values) {
            total = total.add(value);
        }

        return total;
    }

}
