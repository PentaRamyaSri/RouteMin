package com.routemin.RouteMinBackend.engine.degeneracy.graph;

import com.routemin.RouteMinBackend.engine.model.Allocation;
import com.routemin.RouteMinBackend.engine.model.Cell;
import com.routemin.RouteMinBackend.engine.model.InitialSolution;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.*;

@Component
@RequiredArgsConstructor
public class LoopDetectorImpl implements LoopDetector{

    private final GraphHelper graphHelper;
    private final GraphTraversalHelper graphTraversalHelper;


    @Override
    public Optional<List<Cell>> findLoop(
            InitialSolution solution,
            Cell startCell) {

        List<Cell> path = new ArrayList<>();

        Set<LoopNode> visited = new HashSet<>();

        LoopNode startNode = LoopNode.builder()
                .cell(startCell)
                .direction(LoopDirection.START)
                .build();

        List<Allocation> graph =
                new ArrayList<>(solution.getAllocations());

        graph.add(Allocation.builder()
                        .factoryIndex(startCell.getRow())
                        .warehouseIndex(startCell.getColumn())
                        .quantity(BigDecimal.ZERO)
                        .build());
        return dfs(
                graph,
                startNode,
                startCell,
                path,
                visited);
    }

    private List<Cell> getNeighbors(
            List<Allocation> graph,
            LoopNode current){

        return switch (current.getDirection()) {

            case START, VERTICAL ->
                    graphHelper.getHorizontalNeighbors(
                            graph,
                            current.getCell());

            case HORIZONTAL ->
                    graphHelper.getVerticalNeighbors(
                            graph,
                            current.getCell());
        };
    }
    private LoopDirection nextDirection(
            LoopDirection direction) {

        return switch (direction) {

            case START, VERTICAL ->
                    LoopDirection.HORIZONTAL;

            case HORIZONTAL ->
                    LoopDirection.VERTICAL;
        };
    }

    private LoopNode createNode(
            Cell cell,
            LoopDirection direction) {

        return LoopNode.builder()
                .cell(cell)
                .direction(direction)
                .build();
    }
    private Optional<List<Cell>> dfs(
            List<Allocation> graph,

            LoopNode current,

            Cell start,

            List<Cell> path,

            Set<LoopNode> visited) {

        visited.add(current);

        path.add(current.getCell());

        if (current.getDirection() != LoopDirection.START && current.getCell().equals(start) && path.size() >= 5) {
            List<Cell> loop = new ArrayList<>(path);
           // Remove duplicated start node at the end
            loop.remove(loop.size() - 1);

            return Optional.of(loop);
        }

        List<Cell> neighbors = getNeighbors(graph, current);
        neighbors = graphTraversalHelper.filterNeighbors(
                neighbors,
                visited,
                start,
                path);


        for (Cell neighbor : neighbors) {

            LoopDirection next =
                    nextDirection(
                            current.getDirection());

            LoopNode nextNode = createNode(neighbor, next);

            Optional<List<Cell>> loop = dfs(
                    graph,
                    nextNode,
                    start,
                    path,
                    visited);

            if (loop.isPresent()) {
                return loop;
            }
        }

        /*
         * Backtracking
         */
        path.remove(path.size() - 1);

        visited.remove(current);

        return Optional.empty();
    }
}
