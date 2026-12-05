package com.routemin.RouteMinBackend.engine.strategy;

import com.routemin.RouteMinBackend.engine.model.InitialSolution;
import com.routemin.RouteMinBackend.engine.model.WorkingTransportationProblem;

public interface OptimizationAlgorithm {

    InitialSolution solve(WorkingTransportationProblem problem);
}
