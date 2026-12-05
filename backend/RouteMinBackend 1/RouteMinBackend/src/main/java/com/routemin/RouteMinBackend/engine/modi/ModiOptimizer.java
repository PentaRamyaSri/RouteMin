package com.routemin.RouteMinBackend.engine.modi;

import com.routemin.RouteMinBackend.engine.model.InitialSolution;
import com.routemin.RouteMinBackend.engine.model.WorkingTransportationProblem;

public interface ModiOptimizer {

    InitialSolution optimize(InitialSolution initialSolution, WorkingTransportationProblem problem);
}
