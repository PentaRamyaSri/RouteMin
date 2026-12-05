package com.routemin.RouteMinBackend.serviceImpl;

import com.routemin.RouteMinBackend.engine.model.Allocation;
import com.routemin.RouteMinBackend.engine.model.InitialSolution;
import com.routemin.RouteMinBackend.entity.*;
import com.routemin.RouteMinBackend.repository.OptimizationAllocationRepository;
import com.routemin.RouteMinBackend.service.AllocationPersistenceService;
import com.routemin.RouteMinBackend.service.RouteMetricsService;
import com.routemin.RouteMinBackend.service.SnapshotBundle;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AllocationPersistenceServiceImpl implements AllocationPersistenceService {


    private final OptimizationAllocationRepository allocationRepository;
    private final RouteMetricsService routeMetricsService;

    @Override
    public void saveAllocations(
            OptimizationRun optimizationRun,
            SnapshotBundle snapshotBundle,
            InitialSolution optimizedSolution) {

        Map<String, OptimizationRouteSnapshot> routeLookup =
                buildRouteLookup(snapshotBundle);

        List<OptimizationAllocation> allocations =
                buildAllocationEntities(
                        optimizationRun,
                        snapshotBundle,
                        optimizedSolution,
                        routeLookup
                );

        allocationRepository.saveAll(allocations);


    }

    private List<OptimizationAllocation> buildAllocationEntities(
            OptimizationRun optimizationRun,
            SnapshotBundle snapshotBundle,
            InitialSolution optimizedSolution,
            Map<String, OptimizationRouteSnapshot> routeLookup) {

        List<OptimizationAllocation> allocationEntities =
                new ArrayList<>();

        for (Allocation allocation : optimizedSolution.getAllocations()) {

            if (allocation.getFactoryIndex() >= snapshotBundle.factorySnapshots().size()
                    || allocation.getWarehouseIndex() >= snapshotBundle.warehouseSnapshots().size()) {
                continue;
            }

            if (allocation.getQuantity().compareTo(BigDecimal.ZERO) == 0) {
                continue;
            }
            OptimizationFactorySnapshot factorySnapshot =
                    snapshotBundle.factorySnapshots()
                            .get(allocation.getFactoryIndex());

            OptimizationWarehouseSnapshot warehouseSnapshot =
                    snapshotBundle.warehouseSnapshots()
                            .get(allocation.getWarehouseIndex());

            OptimizationRouteSnapshot routeSnapshot =
                    routeLookup.get(
                            buildRouteKey(
                                    factorySnapshot.getFactory().getId(),
                                    warehouseSnapshot.getWarehouse().getId()
                            )
                    );

            BigDecimal allocationCost =
                    calculateAllocationCost(
                            allocation.getQuantity(),
                            routeSnapshot.getCostPerUnit()
                    );

            BigDecimal distanceKm =
                    routeMetricsService.calculateDistanceKm(
                            factorySnapshot.getFactory().getLatitude(),
                            factorySnapshot.getFactory().getLongitude(),
                            warehouseSnapshot.getWarehouse().getLatitude(),
                            warehouseSnapshot.getWarehouse().getLongitude()
                    );

            BigDecimal estimatedTime = routeMetricsService.calculateEstimatedTimeHours(distanceKm);

            allocationEntities.add(
                    buildAllocationEntity(
                            optimizationRun,
                            factorySnapshot,
                            warehouseSnapshot,
                            allocation,
                            routeSnapshot,
                            allocationCost,
                            distanceKm,
                            estimatedTime
                    )
            );
        }

        return allocationEntities;
    }

    private OptimizationAllocation buildAllocationEntity(
            OptimizationRun optimizationRun,
            OptimizationFactorySnapshot factorySnapshot,
            OptimizationWarehouseSnapshot warehouseSnapshot,
            Allocation allocation,
            OptimizationRouteSnapshot routeSnapshot,
            BigDecimal allocationCost,
            BigDecimal distanceKm,
            BigDecimal estimatedTime) {

        return OptimizationAllocation.builder()
                .optimizationRun(optimizationRun)
                .factorySnapshot(factorySnapshot)
                .warehouseSnapshot(warehouseSnapshot)
                .allocatedQuantity(allocation.getQuantity())
                .costPerUnit(routeSnapshot.getCostPerUnit())
                .allocationCost(allocationCost)
                .distanceKm(distanceKm)
                .estimatedTimeHours(estimatedTime)
                .build();
    }

    private Map<String, OptimizationRouteSnapshot> buildRouteLookup(
            SnapshotBundle snapshotBundle) {

        return snapshotBundle.routeSnapshots()
                .stream()
                .collect(Collectors.toMap(
                        route -> buildRouteKey(
                                route.getFactory().getId(),
                                route.getWarehouse().getId()
                        ),
                        Function.identity()
                ));
    }

    private String buildRouteKey(
            Long factoryId,
            Long warehouseId) {

        return factoryId + "-" + warehouseId;
    }

    private BigDecimal calculateAllocationCost(
            BigDecimal quantity,
            BigDecimal costPerUnit) {

        return quantity.multiply(costPerUnit);
    }


}
