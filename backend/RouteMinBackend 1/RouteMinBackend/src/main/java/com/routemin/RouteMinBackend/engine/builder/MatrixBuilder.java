package com.routemin.RouteMinBackend.engine.builder;

import com.routemin.RouteMinBackend.engine.model.TransportationProblem;
import com.routemin.RouteMinBackend.entity.OptimizationFactorySnapshot;
import com.routemin.RouteMinBackend.entity.OptimizationRouteSnapshot;
import com.routemin.RouteMinBackend.entity.OptimizationWarehouseSnapshot;

import java.util.List;

public interface MatrixBuilder {

    TransportationProblem build(
            List<OptimizationFactorySnapshot> factorySnapshots,
            List<OptimizationWarehouseSnapshot> warehouseSnapshots,
            List<OptimizationRouteSnapshot> routeSnapshots
    );
}
