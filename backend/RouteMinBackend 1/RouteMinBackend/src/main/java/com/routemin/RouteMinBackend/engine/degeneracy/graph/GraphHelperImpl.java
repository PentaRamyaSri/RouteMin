package com.routemin.RouteMinBackend.engine.degeneracy.graph;

import com.routemin.RouteMinBackend.engine.model.Allocation;
import com.routemin.RouteMinBackend.engine.model.Cell;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class GraphHelperImpl implements GraphHelper{

    @Override
    public List<Cell> getHorizontalNeighbors(
            List<Allocation> allocations,
            Cell current) {

        List<Cell> neighbors = new ArrayList<>();

        for (Allocation allocation : allocations) {

            if (allocation.getFactoryIndex() != current.getRow()) {
                continue;
            }

            if (allocation.getWarehouseIndex() == current.getColumn()) {
                continue;
            }

            neighbors.add(
                    Cell.builder()
                            .row(allocation.getFactoryIndex())
                            .column(allocation.getWarehouseIndex())
                            .build());
        }

        return neighbors;
    }

    @Override
    public List<Cell> getVerticalNeighbors(
            List<Allocation> allocations,
            Cell current) {

        List<Cell> neighbors = new ArrayList<>();

        for (Allocation allocation : allocations) {

            if (allocation.getWarehouseIndex() != current.getColumn()) {
                continue;
            }

            if (allocation.getFactoryIndex() == current.getRow()) {
                continue;
            }

            neighbors.add(
                    Cell.builder()
                            .row(allocation.getFactoryIndex())
                            .column(allocation.getWarehouseIndex())
                            .build());
        }

        return neighbors;
    }
}
