package com.routemin.RouteMinBackend.engine.VamOptimization.VamStep;

import com.routemin.RouteMinBackend.engine.model.Allocation;
import com.routemin.RouteMinBackend.engine.model.WorkingTransportationProblem;

public interface NormalVamStepExecutor {
    Allocation execute(WorkingTransportationProblem problem);
}
