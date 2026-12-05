package com.routemin.RouteMinBackend.service;

import com.routemin.RouteMinBackend.entity.OptimizationFactorySnapshot;
import com.routemin.RouteMinBackend.entity.OptimizationRouteSnapshot;
import com.routemin.RouteMinBackend.entity.OptimizationWarehouseSnapshot;

import java.util.List;

public record SnapshotBundle(
        List<OptimizationFactorySnapshot> factorySnapshots,
        List<OptimizationWarehouseSnapshot> warehouseSnapshots,
        List<OptimizationRouteSnapshot> routeSnapshots
) {
}
