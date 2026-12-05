package com.routemin.RouteMinBackend.engine.degeneracy;

import com.routemin.RouteMinBackend.engine.model.InitialSolution;
import com.routemin.RouteMinBackend.engine.model.WorkingTransportationProblem;

public interface DegeneracyChecker {

    DegeneracyResult check(
            InitialSolution solution,
            WorkingTransportationProblem problem);
}
