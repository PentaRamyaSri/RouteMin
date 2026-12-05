package com.routemin.RouteMinBackend.engine.degeneracy;

import com.routemin.RouteMinBackend.engine.model.InitialSolution;
import com.routemin.RouteMinBackend.engine.model.WorkingTransportationProblem;
import org.springframework.stereotype.Service;

@Service
public class DegeneracyCheckerImpl implements DegeneracyChecker{

    @Override
    public DegeneracyResult check(InitialSolution solution, WorkingTransportationProblem problem) {

        int requiredAllocations = problem.getRequiredAllocations();

        int currentAllocations = solution.getAllocations().size();

        int missingAllocations = requiredAllocations - currentAllocations;

        return DegeneracyResult.builder()
                .degenerate(currentAllocations < requiredAllocations)
                .requiredAllocations(requiredAllocations)
                .currentAllocations(currentAllocations)
                .missingAllocations(Math.max(0, missingAllocations))
                .build();
    }
}
