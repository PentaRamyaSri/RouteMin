package com.routemin.RouteMinBackend.engine.builder;

import com.routemin.RouteMinBackend.engine.model.TransportationProblem;
import com.routemin.RouteMinBackend.engine.util.OptimizationConstants;
import com.routemin.RouteMinBackend.entity.OptimizationFactorySnapshot;
import com.routemin.RouteMinBackend.entity.OptimizationRouteSnapshot;
import com.routemin.RouteMinBackend.entity.OptimizationWarehouseSnapshot;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

@Component
public class MatrixBuilderImpl implements MatrixBuilder{
    @Override
    public TransportationProblem build(List<OptimizationFactorySnapshot> factorySnapshots, List<OptimizationWarehouseSnapshot> warehouseSnapshots, List<OptimizationRouteSnapshot> routeSnapshots) {
        List<Long> factoryIds = factorySnapshots.stream().map(snapshot -> snapshot.getFactory().getId())
                .collect(Collectors.toList());

        List<Long> warehouseIds = warehouseSnapshots.stream().map(snapshot -> snapshot.getWarehouse().getId())
                .collect(Collectors.toList());

        Map<Long, Integer> factoryIndexMap = buildIndexMap(factoryIds);
        Map<Long, Integer> warehouseIndexMap = buildIndexMap(warehouseIds);

        BigDecimal[] supply = buildSupply(factorySnapshots);
        BigDecimal[] demand = buildDemand(warehouseSnapshots);
        BigDecimal[][] costMatrix = initializeCostMatrix(factorySnapshots.size(), warehouseSnapshots.size());

        boolean[][] restrictedRoutes = new boolean[factorySnapshots.size()][warehouseSnapshots.size()];

//        boolean[][] dummyRoutes = new boolean[factorySnapshots.size()][warehouseSnapshots.size()];

        populateCostMatrix(routeSnapshots, factoryIndexMap,warehouseIndexMap, costMatrix, restrictedRoutes);
        return TransportationProblem.builder()
                .factoryIds(factoryIds)
                .warehouseIds(warehouseIds)
                .supply(supply)
                .demand(demand)
                .costMatrix(costMatrix)
                .restrictedRoutes(restrictedRoutes)
                .build();
    }
    //helpers
    private BigDecimal[] buildSupply(List<OptimizationFactorySnapshot> snapshots) {

        BigDecimal[] supply = new BigDecimal[snapshots.size()];

        for (int i = 0; i < snapshots.size(); i++) {
            supply[i] = snapshots.get(i).getSupply();
        }

        return supply;

    }

    private BigDecimal[] buildDemand(List<OptimizationWarehouseSnapshot> snapshots) {

        BigDecimal[] demand = new BigDecimal[snapshots.size()];
        for (int i = 0; i < snapshots.size(); i++) {
            demand[i] = snapshots.get(i).getDemand();
        }

        return demand;
    }

    private BigDecimal[][] initializeCostMatrix(int rows, int columns) {

        BigDecimal[][] matrix = new BigDecimal[rows][columns];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                matrix[i][j] = OptimizationConstants.INFINITE_COST;
            }
        }
        return matrix;

    }
    private void populateCostMatrix(List<OptimizationRouteSnapshot> routes, Map<Long, Integer> factoryIndexMap,
                                    Map<Long, Integer> warehouseIndexMap, BigDecimal[][] costMatrix, boolean[][] restrictedRoutes) {


        for (OptimizationRouteSnapshot route : routes) {
            Integer row = factoryIndexMap.get(route.getFactory().getId());
            Integer column = warehouseIndexMap.get(route.getWarehouse().getId());

            if (Boolean.TRUE.equals(route.getRestricted())) {
                restrictedRoutes[row][column] = true;
                costMatrix[row][column] = OptimizationConstants.INFINITE_COST;
            }
            else {
                costMatrix[row][column] = route.getCostPerUnit();
            }
        }

    }

    private Map<Long, Integer> buildIndexMap(List<Long> ids) {
        Map<Long, Integer> indexMap = new HashMap<>();

        for (int i = 0; i < ids.size(); i++) {
            indexMap.put(ids.get(i), i);
        }

        return indexMap;
    }

}
