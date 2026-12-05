package com.routemin.RouteMinBackend.engine.VamOptimization.simulation;

import com.routemin.RouteMinBackend.engine.model.Allocation;
import com.routemin.RouteMinBackend.engine.model.WorkingTransportationProblem;

public interface SimulationVamStepExecutor {

    Allocation execute(
            WorkingTransportationProblem problem);
}
