package com.routemin.RouteMinBackend.engine.degeneracy.graph;

import com.routemin.RouteMinBackend.engine.model.Cell;
import com.routemin.RouteMinBackend.engine.model.InitialSolution;

import java.util.List;
import java.util.Optional;

public interface LoopDetector {

    Optional<List<Cell>> findLoop(
            InitialSolution solution,
            Cell startCell);

}
