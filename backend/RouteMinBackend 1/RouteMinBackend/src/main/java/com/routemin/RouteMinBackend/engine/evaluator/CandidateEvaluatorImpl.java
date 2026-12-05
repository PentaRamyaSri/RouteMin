package com.routemin.RouteMinBackend.engine.evaluator;

import com.routemin.RouteMinBackend.engine.VamOptimization.simulation.CandidateSimulationService;
import com.routemin.RouteMinBackend.engine.VamOptimization.simulation.SimulationResult;
import com.routemin.RouteMinBackend.engine.VamOptimization.simulation.SimulationStatus;
import com.routemin.RouteMinBackend.engine.helper.AllocationHelper;
import com.routemin.RouteMinBackend.engine.model.Cell;
import com.routemin.RouteMinBackend.engine.model.WorkingTransportationProblem;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CandidateEvaluatorImpl implements CandidateEvaluator {

    private final CandidateSimulationService simulationService;

    @Override
    public Cell selectBestCandidate(
            WorkingTransportationProblem problem,
            List<Cell> candidates) {

        if (candidates == null || candidates.isEmpty()) {
            return null;
        }

        SimulationResult best = null;

        for (Cell candidate : candidates) {
            SimulationResult result = simulationService.simulate(problem, candidate);
            if (result.getStatus() != SimulationStatus.COMPLETED) {
                continue;
            }
            if (best == null) {
                best = result;
            }
        }

        if (best != null) {
            return best.getCandidate();
        }

        return candidates.getFirst();

    }


}
