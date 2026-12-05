package com.routemin.RouteMinBackend.mapper;


import com.routemin.RouteMinBackend.dto.request.FactorySupplyRequest;
import com.routemin.RouteMinBackend.dto.request.RouteCostRequest;
import com.routemin.RouteMinBackend.dto.request.WarehouseDemandRequest;
import com.routemin.RouteMinBackend.entity.*;
import org.springframework.stereotype.Component;

@Component
public class OptimizationMapper {

    public OptimizationFactorySnapshot toFactorySnapshot(
            OptimizationRun optimizationRun, Factory factory,
            FactorySupplyRequest request) {

        return OptimizationFactorySnapshot.builder()
                .optimizationRun(optimizationRun)
                .factory(factory)
                .supply(request.getSupply())
                .build();
    }

    public OptimizationWarehouseSnapshot toWarehouseSnapshot(
            OptimizationRun optimizationRun, Warehouse warehouse,
            WarehouseDemandRequest request) {

        return OptimizationWarehouseSnapshot.builder()
                .optimizationRun(optimizationRun)
                .warehouse(warehouse)
                .demand(request.getDemand())
                .build();
    }

    public OptimizationRouteSnapshot toRouteSnapshot(
            OptimizationRun optimizationRun, Factory factory,
            Warehouse warehouse, RouteCostRequest request) {

        return OptimizationRouteSnapshot.builder()
                .optimizationRun(optimizationRun)
                .factory(factory)
                .warehouse(warehouse)
                .costPerUnit(request.getCostPerUnit())
                .restricted(request.getRestricted())
                .build();
    }


}
