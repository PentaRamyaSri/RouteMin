package com.routemin.RouteMinBackend.engine.degeneracy.graph;

import com.routemin.RouteMinBackend.engine.model.Allocation;
import com.routemin.RouteMinBackend.engine.model.Cell;

import java.util.List;

public interface GraphHelper {

    List<Cell> getHorizontalNeighbors(
            List<Allocation> allocations,
            Cell current);

    List<Cell> getVerticalNeighbors(
            List<Allocation> allocations,
            Cell current);
}
