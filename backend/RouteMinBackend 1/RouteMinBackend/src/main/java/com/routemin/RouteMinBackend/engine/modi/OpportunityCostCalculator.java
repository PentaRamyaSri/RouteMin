package com.routemin.RouteMinBackend.engine.modi;

import com.routemin.RouteMinBackend.engine.model.InitialSolution;
import com.routemin.RouteMinBackend.engine.model.WorkingTransportationProblem;
import com.routemin.RouteMinBackend.engine.modi.model.OpportunityCostMatrix;
import com.routemin.RouteMinBackend.engine.modi.model.PotentialResult;

public interface OpportunityCostCalculator {

    OpportunityCostMatrix calculate(
            InitialSolution solution,
            WorkingTransportationProblem problem,
            PotentialResult potentials);

}
