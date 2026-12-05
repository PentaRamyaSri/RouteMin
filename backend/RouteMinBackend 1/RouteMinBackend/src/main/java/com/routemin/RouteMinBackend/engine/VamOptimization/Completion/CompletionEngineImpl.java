package com.routemin.RouteMinBackend.engine.VamOptimization.Completion;

import com.routemin.RouteMinBackend.engine.VamOptimization.VamStep.NormalVamStepExecutor;
import com.routemin.RouteMinBackend.engine.VamOptimization.simulation.SimulationVamStepExecutor;
import com.routemin.RouteMinBackend.engine.model.Allocation;
import com.routemin.RouteMinBackend.engine.model.WorkingTransportationProblem;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CompletionEngineImpl implements CompletionEngine {

    private final SimulationVamStepExecutor simulationVamStepExecutor;


    @Override
    public CompletionResult complete(
            WorkingTransportationProblem problem){
        System.out.println("Completion Engine Started");
        List<Allocation> allocations = new ArrayList<>();

        while (!isFinished(problem)) {

            System.out.println("Remaining Supply : "
                    + Arrays.toString(problem.getSupply()));

            System.out.println("Remaining Demand : "
                    + Arrays.toString(problem.getDemand()));

            Allocation allocation =
                    simulationVamStepExecutor.execute(problem);
            if (allocation == null) {

                return CompletionResult.builder()
                        .completed(false)
                        .allocations(allocations)
                        .totalCost(BigDecimal.ZERO)
                        .build();
            }

            System.out.println("Allocated : "
                    + allocation.getQuantity());

            allocations.add(allocation);
        }
        System.out.println("Completion Finished");

        return CompletionResult.builder()
                .completed(true)
                .allocations(allocations)
                .totalCost(BigDecimal.ZERO)
                .build();
    }

    protected boolean isFinished(WorkingTransportationProblem problem) {
        for (int row = 0; row < problem.getFactoryCount(); row++) {
            if (!problem.isFactoryExhausted(row)) {
                return false;
            }
        }

        for (int column = 0; column < problem.getWarehouseCount(); column++) {
            if (!problem.isWarehouseExhausted(column)) {
                return false;
            }
        }
        return true;
    }
}
