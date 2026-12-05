package com.routemin.RouteMinBackend.engine.VamOptimization.simulation;

import com.routemin.RouteMinBackend.engine.model.Cell;
import com.routemin.RouteMinBackend.engine.model.WorkingTransportationProblem;

public interface CandidateSimulationService {

    SimulationResult simulate(
            WorkingTransportationProblem problem,
            Cell candidate
    );
}
