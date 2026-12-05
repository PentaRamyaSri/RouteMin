package com.routemin.RouteMinBackend.engine.degeneracy;

import com.routemin.RouteMinBackend.engine.degeneracy.graph.LoopDetector;
import com.routemin.RouteMinBackend.engine.model.Allocation;
import com.routemin.RouteMinBackend.engine.model.Cell;
import com.routemin.RouteMinBackend.engine.model.InitialSolution;
import com.routemin.RouteMinBackend.engine.model.WorkingTransportationProblem;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class DegeneracyHandlerImpl implements DegeneracyHandler{

    private final DegeneracyChecker degeneracyChecker;
    private final LoopDetector loopDetector;

    public DegeneracyHandlerImpl(DegeneracyChecker degeneracyChecker, LoopDetector loopDetector) {
        this.degeneracyChecker = degeneracyChecker;
        this.loopDetector = loopDetector;
    }

    @Override
    public InitialSolution handle(InitialSolution solution, WorkingTransportationProblem problem) {

        DegeneracyResult result =
                degeneracyChecker.check(
                        solution,
                        problem);

        if (!result.isDegenerate()) {
            return solution;
        }

        return placeEpsilon(
                solution,
                problem,
                result.getMissingAllocations());
    }

    private InitialSolution placeEpsilon(
            InitialSolution solution,
            WorkingTransportationProblem problem,
            int missing) {

        for (int row = 0; row < problem.getFactoryCount(); row++) {

            for (int column = 0; column < problem.getWarehouseCount(); column++) {

                if (isAllocated(solution, row, column)) {
                    continue;
                }

                Cell candidate = Cell.builder()
                        .row(row)
                        .column(column)
                        .build();

                if (loopDetector.findLoop(solution, candidate).isPresent()) {
                    continue;
                }

                addEpsilon(solution, row, column);

                missing--;

                if (missing == 0) {
                    return solution;
                }
            }
        }

        throw new IllegalStateException(
                "Unable to place epsilon allocation.");
    }

    private boolean isAllocated(
            InitialSolution solution,
            int row,
            int column) {

        for (Allocation allocation : solution.getAllocations()) {

            if (allocation.getFactoryIndex() == row
                    && allocation.getWarehouseIndex() == column) {
                return true;
            }
        }

        return false;
    }

    private void addEpsilon(
            InitialSolution solution,
            int row,
            int column) {

        solution.getAllocations().add(

                Allocation.builder()
                        .factoryIndex(row)
                        .warehouseIndex(column)
                        .quantity(BigDecimal.ZERO)
                        .build());
    }
}
