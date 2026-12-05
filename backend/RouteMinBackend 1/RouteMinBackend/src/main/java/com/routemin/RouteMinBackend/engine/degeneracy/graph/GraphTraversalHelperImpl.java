package com.routemin.RouteMinBackend.engine.degeneracy.graph;

import com.routemin.RouteMinBackend.engine.model.Cell;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Component
public class GraphTraversalHelperImpl
        implements GraphTraversalHelper {

    private static final int MINIMUM_LOOP_SIZE = 4;

    @Override
    public List<Cell> filterNeighbors(
            List<Cell> neighbors,
            Set<LoopNode> visited,
            Cell start,
            List<Cell> path) {

        List<Cell> filtered = new ArrayList<>();

        for (Cell neighbor : neighbors) {

            /*
             * Allow returning to the start
             * only if it completes a valid loop.
             */
            if (neighbor.equals(start)) {

                if (path.size() >= MINIMUM_LOOP_SIZE) {
                    filtered.add(neighbor);
                }

                continue;
            }

            boolean alreadyVisited = visited.stream()
                    .map(LoopNode::getCell)
                    .anyMatch(cell -> cell.equals(neighbor));

            if (!alreadyVisited) {
                filtered.add(neighbor);
            }
        }

        return filtered;
    }
}