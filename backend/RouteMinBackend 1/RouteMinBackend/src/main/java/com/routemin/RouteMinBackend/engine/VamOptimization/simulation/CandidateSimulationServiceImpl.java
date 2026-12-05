package com.routemin.RouteMinBackend.engine.VamOptimization.simulation;

import com.routemin.RouteMinBackend.engine.VamOptimization.Completion.CompletionEngine;
import com.routemin.RouteMinBackend.engine.VamOptimization.Completion.CompletionResult;
import com.routemin.RouteMinBackend.engine.helper.AllocationHelper;
import com.routemin.RouteMinBackend.engine.model.Allocation;
import com.routemin.RouteMinBackend.engine.model.Cell;
import com.routemin.RouteMinBackend.engine.model.WorkingTransportationProblem;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CandidateSimulationServiceImpl implements CandidateSimulationService{

    private final AllocationHelper allocationHelper;
    private final CompletionEngine completionEngine;

    @Override
    public SimulationResult simulate(
            WorkingTransportationProblem originalProblem,
            Cell candidate) {

        // Step 1
        WorkingTransportationProblem copy = originalProblem.copy();
        System.out.println("================================");
        System.out.println("Simulating Candidate : " + candidate);

        // Step 2
        Allocation allocation =
                allocationHelper.allocate(
                        copy,
                        candidate.getRow(),
                        candidate.getColumn());

        // Step 3
//        deactivateCompletedRoutes(copy, candidate);

        // Step 4
        CompletionResult result =
                completionEngine.complete(copy);

        // Step 5
        List<Allocation> allocations = new ArrayList<>();
        System.out.println("Allocated : " + allocation.getQuantity());
        allocations.add(allocation);
        if (result.getAllocations() != null) {
            allocations.addAll(result.getAllocations());
        }
        System.out.println("Simulation Finished");

        return SimulationResult.builder()
                .candidate(candidate)
                .status(result.isCompleted()
                        ? SimulationStatus.COMPLETED
                        : SimulationStatus.INFEASIBLE)
                .allocations(allocations)
                .totalCost(BigDecimal.ZERO)
                .build();
    }
}
