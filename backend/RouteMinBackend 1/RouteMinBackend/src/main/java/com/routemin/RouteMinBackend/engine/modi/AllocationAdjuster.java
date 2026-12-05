package com.routemin.RouteMinBackend.engine.modi;

import com.routemin.RouteMinBackend.engine.model.Cell;
import com.routemin.RouteMinBackend.engine.model.InitialSolution;

public interface AllocationAdjuster {

    InitialSolution adjust(InitialSolution solution, Cell enteringCell);

}
