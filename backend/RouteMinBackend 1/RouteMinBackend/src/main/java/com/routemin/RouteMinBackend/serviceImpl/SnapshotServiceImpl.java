package com.routemin.RouteMinBackend.serviceImpl;


import com.routemin.RouteMinBackend.dto.request.FactorySupplyRequest;
import com.routemin.RouteMinBackend.dto.request.GenerateOptimizationRequest;
import com.routemin.RouteMinBackend.dto.request.RouteCostRequest;
import com.routemin.RouteMinBackend.dto.request.WarehouseDemandRequest;
import com.routemin.RouteMinBackend.entity.*;
import com.routemin.RouteMinBackend.exception.ResourceNotFoundException;
import com.routemin.RouteMinBackend.mapper.OptimizationMapper;
import com.routemin.RouteMinBackend.repository.*;
import com.routemin.RouteMinBackend.service.SnapshotBundle;
import com.routemin.RouteMinBackend.service.SnapshotService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class SnapshotServiceImpl implements SnapshotService {

    private final FactoryRepository factoryRepository;
    private final WarehouseRepository warehouseRepository;

    private final OptimizationFactorySnapshotRepository factorySnapshotRepository;
    private final OptimizationWarehouseSnapshotRepository warehouseSnapshotRepository;
    private final OptimizationRouteSnapshotRepository routeSnapshotRepository;

    private final OptimizationMapper optimizationMapper;

    //helper methods
    private Map<Long, Factory> loadFactories(
            GenerateOptimizationRequest request) {

        List<Long> ids = request.getFactories()
                .stream()
                .map(FactorySupplyRequest::getFactoryId)
                .toList();

        return factoryRepository.findAllById(ids)
                .stream()
                .collect(Collectors.toMap(
                        Factory::getId,
                        Function.identity()
                ));
    }

    private Map<Long, Warehouse> loadWarehouses(
            GenerateOptimizationRequest request) {

        List<Long> ids = request.getWarehouses()
                .stream()
                .map(WarehouseDemandRequest::getWarehouseId)
                .toList();

        return warehouseRepository.findAllById(ids)
                .stream()
                .collect(Collectors.toMap(
                        Warehouse::getId,
                        Function.identity()
                ));
    }

    @Override
    public SnapshotBundle saveSnapshots(
            OptimizationRun optimizationRun,
            GenerateOptimizationRequest request) {

        Map<Long, Factory> factoryMap = loadFactories(request);

        Map<Long, Warehouse> warehouseMap = loadWarehouses(request);

        List<OptimizationFactorySnapshot> factorySnapshots =
                saveFactorySnapshots(
                        optimizationRun,
                        request,
                        factoryMap);

        List<OptimizationWarehouseSnapshot> warehouseSnapshots =
                saveWarehouseSnapshots(
                        optimizationRun,
                        request,
                        warehouseMap);

        List<OptimizationRouteSnapshot> routeSnapshots =
                saveRouteSnapshots(
                        optimizationRun,
                        request,
                        factoryMap,
                        warehouseMap);

        return new SnapshotBundle(
                factorySnapshots,
                warehouseSnapshots,
                routeSnapshots);
    }

    private List<OptimizationFactorySnapshot> saveFactorySnapshots(
            OptimizationRun optimizationRun,
            GenerateOptimizationRequest request,
            Map<Long, Factory> factoryMap) {

        List<OptimizationFactorySnapshot> snapshots = new ArrayList<>();

        for (FactorySupplyRequest factoryRequest : request.getFactories()) {

            Factory factory = factoryMap.get(factoryRequest.getFactoryId());

            if (factory == null) {
                throw new ResourceNotFoundException(
                        "Factory not found : "
                                + factoryRequest.getFactoryId());
            }

            snapshots.add(
                    optimizationMapper.toFactorySnapshot(
                            optimizationRun,
                            factory,
                            factoryRequest));
        }

        return factorySnapshotRepository.saveAll(snapshots);
    }

    private List<OptimizationWarehouseSnapshot> saveWarehouseSnapshots(
            OptimizationRun optimizationRun,
            GenerateOptimizationRequest request,
            Map<Long, Warehouse> warehouseMap) {

        List<OptimizationWarehouseSnapshot> snapshots = new ArrayList<>();

        for (WarehouseDemandRequest warehouseRequest : request.getWarehouses()) {

            Warehouse warehouse =
                    warehouseMap.get(warehouseRequest.getWarehouseId());

            if (warehouse == null) {
                throw new ResourceNotFoundException(
                        "Warehouse not found : "
                                + warehouseRequest.getWarehouseId());
            }

            snapshots.add(
                    optimizationMapper.toWarehouseSnapshot(
                            optimizationRun,
                            warehouse,
                            warehouseRequest));
        }

        return warehouseSnapshotRepository.saveAll(snapshots);
    }

    private List<OptimizationRouteSnapshot> saveRouteSnapshots(
            OptimizationRun optimizationRun,
            GenerateOptimizationRequest request,
            Map<Long, Factory> factoryMap,
            Map<Long, Warehouse> warehouseMap) {

        List<OptimizationRouteSnapshot> snapshots = new ArrayList<>();

        for (RouteCostRequest routeRequest : request.getRoutes()) {

            Factory factory =
                    factoryMap.get(routeRequest.getFactoryId());

            if (factory == null) {
                throw new ResourceNotFoundException(
                        "Factory not found : "
                                + routeRequest.getFactoryId());
            }

            Warehouse warehouse =
                    warehouseMap.get(routeRequest.getWarehouseId());

            if (warehouse == null) {
                throw new ResourceNotFoundException(
                        "Warehouse not found : "
                                + routeRequest.getWarehouseId());
            }

            snapshots.add(
                    optimizationMapper.toRouteSnapshot(
                            optimizationRun,
                            factory,
                            warehouse,
                            routeRequest));
        }

        return routeSnapshotRepository.saveAll(snapshots);
    }
}
