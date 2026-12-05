package com.routemin.RouteMinBackend.engine.algorithm.vam;

import com.routemin.RouteMinBackend.engine.VamOptimization.Completion.CompletionEngine;
import com.routemin.RouteMinBackend.engine.VamOptimization.Completion.CompletionResult;
import com.routemin.RouteMinBackend.engine.VamOptimization.VamStep.NormalVamStepExecutor;
import com.routemin.RouteMinBackend.engine.evaluator.CandidateEvaluator;
import com.routemin.RouteMinBackend.engine.helper.AllocationHelper;
import com.routemin.RouteMinBackend.engine.model.*;
import com.routemin.RouteMinBackend.engine.strategy.AbstractInitialSolutionAlgorithm;
import com.routemin.RouteMinBackend.engine.util.OptimizationConstants;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Component
public class VogelApproximationAlgorithm extends AbstractInitialSolutionAlgorithm {

    private final NormalVamStepExecutor normalVamStepExecutor;

    public VogelApproximationAlgorithm(AllocationHelper allocationHelper, NormalVamStepExecutor normalVamStepExecutor) {
        super(allocationHelper);
        this.normalVamStepExecutor = normalVamStepExecutor;

    }


    @Override
    protected List<Allocation> performAllocation(
            WorkingTransportationProblem problem) {

        List<Allocation> allocations = new ArrayList<>();

        while (!isFinished(problem)) {

            Allocation allocation =
                    normalVamStepExecutor.execute(problem);

            if (allocation == null) {
                break;
            }

            allocations.add(allocation);
        }

        return allocations;
    }



}
