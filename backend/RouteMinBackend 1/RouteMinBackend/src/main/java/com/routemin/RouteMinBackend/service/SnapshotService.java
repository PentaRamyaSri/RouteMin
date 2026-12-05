package com.routemin.RouteMinBackend.service;

import com.routemin.RouteMinBackend.dto.request.GenerateOptimizationRequest;
import com.routemin.RouteMinBackend.entity.OptimizationRun;

public interface SnapshotService {

    SnapshotBundle saveSnapshots(
            OptimizationRun optimizationRun,
            GenerateOptimizationRequest request);
}
