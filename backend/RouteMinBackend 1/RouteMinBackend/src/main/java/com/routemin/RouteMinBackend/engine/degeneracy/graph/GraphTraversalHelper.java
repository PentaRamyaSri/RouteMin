package com.routemin.RouteMinBackend.engine.degeneracy.graph;

import com.routemin.RouteMinBackend.engine.model.Cell;

import java.util.List;
import java.util.Set;

public interface GraphTraversalHelper {
    List<Cell> filterNeighbors(
            List<Cell> neighbors,
            Set<LoopNode> visited,
            Cell start,
            List<Cell> path);
}
