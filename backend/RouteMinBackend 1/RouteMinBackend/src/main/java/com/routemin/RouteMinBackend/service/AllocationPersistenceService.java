package com.routemin.RouteMinBackend.service;

import com.routemin.RouteMinBackend.engine.model.InitialSolution;
import com.routemin.RouteMinBackend.entity.OptimizationRun;

public interface AllocationPersistenceService {

    void saveAllocations(OptimizationRun optimizationRun, SnapshotBundle snapshotBundle,
            InitialSolution optimizedSolution);
}
