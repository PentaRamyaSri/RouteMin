package com.routemin.RouteMinBackend.serviceImpl;

import com.routemin.RouteMinBackend.dto.response.MatrixFactoryResponse;
import com.routemin.RouteMinBackend.dto.response.MatrixRouteResponse;
import com.routemin.RouteMinBackend.dto.response.MatrixWarehouseResponse;
import com.routemin.RouteMinBackend.dto.response.OptimizationMatrixResponse;
import com.routemin.RouteMinBackend.entity.OptimizationFactorySnapshot;
import com.routemin.RouteMinBackend.entity.OptimizationRouteSnapshot;
import com.routemin.RouteMinBackend.entity.OptimizationRun;
import com.routemin.RouteMinBackend.entity.OptimizationWarehouseSnapshot;
import com.routemin.RouteMinBackend.exception.ResourceNotFoundException;
import com.routemin.RouteMinBackend.repository.OptimizationFactorySnapshotRepository;
import com.routemin.RouteMinBackend.repository.OptimizationRouteSnapshotRepository;
import com.routemin.RouteMinBackend.repository.OptimizationRunRepository;
import com.routemin.RouteMinBackend.repository.OptimizationWarehouseSnapshotRepository;
import com.routemin.RouteMinBackend.service.OptimizationMatrixService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OptimizationMatrixServiceImpl implements OptimizationMatrixService {

    private final OptimizationRunRepository optimizationRunRepository;

    private final OptimizationFactorySnapshotRepository factorySnapshotRepository;

    private final OptimizationWarehouseSnapshotRepository warehouseSnapshotRepository;

    private final OptimizationRouteSnapshotRepository routeSnapshotRepository;

    @Override
    public OptimizationMatrixResponse getOptimizationMatrix(Long optimizationRunId) {

        OptimizationRun optimizationRun =
                optimizationRunRepository
                        .findByIdAndDeletedFalse(optimizationRunId)
                        .orElseThrow(() ->
                                new ResourceNotFoundException("Optimization Run not found with id : " + optimizationRunId));

        List<OptimizationFactorySnapshot> factorySnapshots =
                factorySnapshotRepository.findByOptimizationRun(
                        optimizationRun);

        List<OptimizationWarehouseSnapshot> warehouseSnapshots =
                warehouseSnapshotRepository.findByOptimizationRun(
                        optimizationRun);

        List<OptimizationRouteSnapshot> routeSnapshots =
                routeSnapshotRepository.findByOptimizationRun(
                        optimizationRun);

        return OptimizationMatrixResponse.builder()
                .runName(optimizationRun.getRunName())
                .algorithm(optimizationRun.getAlgorithm())
                .factories(mapFactories(factorySnapshots))
                .warehouses(mapWarehouses(warehouseSnapshots))
                .routes(mapRoutes(routeSnapshots))
                .build();
    }

    private List<MatrixFactoryResponse> mapFactories(
            List<OptimizationFactorySnapshot> factorySnapshots) {

        return factorySnapshots.stream()
                .map(factorySnapshot ->
                        MatrixFactoryResponse.builder()
                                .factoryId(factorySnapshot.getFactory().getId())
                                .factoryName(factorySnapshot.getFactory().getFactoryName())
                                .supply(factorySnapshot.getSupply())
                                .build())
                .toList();
    }

    private List<MatrixWarehouseResponse> mapWarehouses(
            List<OptimizationWarehouseSnapshot> warehouseSnapshots) {

        return warehouseSnapshots.stream()
                .map(warehouseSnapshot ->
                        MatrixWarehouseResponse.builder()
                                .warehouseId(warehouseSnapshot.getWarehouse().getId())
                                .warehouseName(warehouseSnapshot.getWarehouse().getWarehouseName())
                                .demand(warehouseSnapshot.getDemand())
                                .build())
                .toList();
    }

    private List<MatrixRouteResponse> mapRoutes(
            List<OptimizationRouteSnapshot> routeSnapshots) {

        return routeSnapshots.stream()
                .map(routeSnapshot ->
                        MatrixRouteResponse.builder()
                                .factoryId(routeSnapshot.getFactory().getId())
                                .warehouseId(routeSnapshot.getWarehouse().getId())
                                .costPerUnit(routeSnapshot.getCostPerUnit())
                                .restricted(routeSnapshot.getRestricted())
                                .build())
                .toList();
    }
}
