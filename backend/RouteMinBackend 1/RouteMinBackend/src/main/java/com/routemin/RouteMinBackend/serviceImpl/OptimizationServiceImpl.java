package com.routemin.RouteMinBackend.serviceImpl;

import com.routemin.RouteMinBackend.entity.*;
import com.routemin.RouteMinBackend.enums.AlgorithmType;
import com.routemin.RouteMinBackend.enums.OptimizationStatus;
import com.routemin.RouteMinBackend.dto.response.AllocationResponse;
import com.routemin.RouteMinBackend.dto.response.GenerateOptimizationResponse;
import com.routemin.RouteMinBackend.dto.request.GenerateOptimizationRequest;
import com.routemin.RouteMinBackend.engine.balancer.MatrixBalancer;
import com.routemin.RouteMinBackend.engine.builder.MatrixBuilder;
import com.routemin.RouteMinBackend.engine.builder.WorkingProblemBuilder;
import com.routemin.RouteMinBackend.engine.degeneracy.DegeneracyHandler;
import com.routemin.RouteMinBackend.engine.factory.AlgorithmFactory;
import com.routemin.RouteMinBackend.engine.model.Allocation;
import com.routemin.RouteMinBackend.engine.model.InitialSolution;
import com.routemin.RouteMinBackend.engine.model.TransportationProblem;
import com.routemin.RouteMinBackend.engine.model.WorkingTransportationProblem;
import com.routemin.RouteMinBackend.engine.modi.ModiOptimizer;
import com.routemin.RouteMinBackend.engine.strategy.OptimizationAlgorithm;
import com.routemin.RouteMinBackend.exception.ResourceNotFoundException;
import com.routemin.RouteMinBackend.repository.OptimizationRunRepository;
import com.routemin.RouteMinBackend.service.*;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class OptimizationServiceImpl implements OptimizationService {

    private final OptimizationRunRepository optimizationRunRepository;
    private final SnapshotService snapshotService;
    private final MatrixBuilder matrixBuilder;
    private final MatrixBalancer matrixBalancer;
    private final WorkingProblemBuilder workingProblemBuilder;
    private final AlgorithmFactory algorithmFactory;
    private final DegeneracyHandler degeneracyHandler;
    private final ModiOptimizer modiOptimizer;
    private final AllocationPersistenceService allocationPersistenceService;
    private final CurrentUserService currentUserService;
    private final AuditLogServiceImpl auditLogService;
    private final SubscriptionUsageService subscriptionUsageService;


    @Override
    public GenerateOptimizationResponse optimize(GenerateOptimizationRequest request) {

        long startTime = System.currentTimeMillis();
        OptimizationRun run = null;
        run = createOptimizationRun(request);
        subscriptionUsageService.consumeRunCredit(request.getAlgorithm());
        try{
            SnapshotBundle snapshotBundle =
                    snapshotService.saveSnapshots(run, request);

            TransportationProblem transportationProblem =
                    buildTransportationProblem(snapshotBundle);

            WorkingTransportationProblem workingProblem =
                    workingProblemBuilder.build(transportationProblem);
            InitialSolution initialSolution =
                    generateInitialSolution(
                            workingProblem,
                            request.getAlgorithm());
            InitialSolution optimizedSolution =
                    optimizeSolution(
                            initialSolution,
                            workingProblem);
            long executionTime =
                    System.currentTimeMillis() - startTime;

            System.out.println("========== DEBUG ==========");
            System.out.println("Initial Cost   : " + initialSolution.getTotalCost());
            System.out.println("Optimized Cost : " + optimizedSolution.getTotalCost());
            System.out.println("===========================");

            run = updateOptimizationRun(
                    run,
                    initialSolution,
                    optimizedSolution,
                    executionTime);
            InitialSolution responseSolution =
                    getResponseSolution(
                            request.getAlgorithm(),
                            initialSolution,
                            optimizedSolution
                    );
            allocationPersistenceService.saveAllocations(
                    run,
                    snapshotBundle,
                    responseSolution
            );
            
            Register user = currentUserService.getCurrentUser();
            AlgorithmType algorithm =request.getAlgorithm();
            
            auditLogService.logActivity(
                    user.getRegId(),
                    ActionType.CREATED,
                    "Optimization Allocation",
                    run.getId(),
                    algorithm + " optimization executed successfully");

            return buildResponse(
                    run,
                    responseSolution,
                    snapshotBundle);
        }
        catch (Exception ex) {

            if (run != null) {
                run.setStatus(OptimizationStatus.FAILED);
                optimizationRunRepository.save(run);
            }

            throw ex;
        }

    }


    private OptimizationRun createOptimizationRun(
            GenerateOptimizationRequest request) {

        Register currentUser = currentUserService.getCurrentUser();

        OptimizationRun run = OptimizationRun.builder()
                .runName(request.getRunName())
                .algorithm(request.getAlgorithm())
                .status(OptimizationStatus.PROCESSING)
                .createdBy(currentUser)
                .createdAt(LocalDateTime.now())
                .build();

        return optimizationRunRepository.save(run);
    }

    private TransportationProblem buildTransportationProblem(
            SnapshotBundle snapshotBundle) {

        TransportationProblem problem = matrixBuilder.build(
                snapshotBundle.factorySnapshots(),
                snapshotBundle.warehouseSnapshots(),
                snapshotBundle.routeSnapshots());

        return matrixBalancer.balance(problem);
    }

    private InitialSolution generateInitialSolution(
            WorkingTransportationProblem workingProblem,
            AlgorithmType algorithmType) {

        OptimizationAlgorithm algorithm =
                algorithmFactory.getAlgorithm(algorithmType);

        return algorithm.solve(workingProblem);
    }

    private InitialSolution optimizeSolution(
            InitialSolution solution,
            WorkingTransportationProblem workingProblem) {

        solution = degeneracyHandler.handle(
                solution,
                workingProblem);

        solution = modiOptimizer.optimize(
                solution,
                workingProblem);

        return solution;
    }

    private OptimizationRun updateOptimizationRun(
            OptimizationRun run,
            InitialSolution initialSolution,
            InitialSolution optimizedSolution,
            long executionTimeMs) {


        run.setBaselineCost(initialSolution.getTotalCost());

        run.setOptimizedCost(optimizedSolution.getTotalCost());

        run.setTotalSavings(
                initialSolution.getTotalCost()
                        .subtract(optimizedSolution.getTotalCost()));

        run.setExecutionTimeMs(executionTimeMs);

        run.setStatus(OptimizationStatus.COMPLETED);

        return optimizationRunRepository.save(run);
    }

    private GenerateOptimizationResponse buildResponse(
            OptimizationRun run,
            InitialSolution solution,
            SnapshotBundle snapshotBundle) {

        List<AllocationResponse> allocations =
                solution.getAllocations()
                        .stream()
                        .filter(allocation ->
                                allocation.getFactoryIndex()
                                        < snapshotBundle.factorySnapshots().size()
                                        && allocation.getWarehouseIndex()
                                        < snapshotBundle.warehouseSnapshots().size()
                                        && allocation.getQuantity()
                                        .compareTo(BigDecimal.ZERO) > 0)
                        .map(allocation ->
                                mapAllocation(allocation, snapshotBundle))
                        .toList();

        return GenerateOptimizationResponse.builder()
                .optimizationRunId(run.getId())
                .runName(run.getRunName())
                .algorithm(run.getAlgorithm())
                .initialCost(run.getBaselineCost())
                .optimizedCost(run.getOptimizedCost())
                .totalSavings(run.getTotalSavings())
                .status(run.getStatus())
                .message("Optimization completed successfully.")
                .allocations(allocations)
                .build();
    }
    private AllocationResponse mapAllocation(
            Allocation allocation,
            SnapshotBundle snapshotBundle) {

        OptimizationFactorySnapshot factorySnapshot =
                snapshotBundle.factorySnapshots()
                        .get(allocation.getFactoryIndex());

        OptimizationWarehouseSnapshot warehouseSnapshot =
                snapshotBundle.warehouseSnapshots()
                        .get(allocation.getWarehouseIndex());

        OptimizationRouteSnapshot routeSnapshot =
                snapshotBundle.routeSnapshots()
                        .stream()
                        .filter(route ->
                                route.getFactory().getId()
                                        .equals(factorySnapshot.getFactory().getId())
                                        &&
                                        route.getWarehouse().getId()
                                                .equals(warehouseSnapshot.getWarehouse().getId()))
                        .findFirst()
                        .orElseThrow();

        BigDecimal totalCost =
                allocation.getQuantity()
                        .multiply(routeSnapshot.getCostPerUnit());

        return AllocationResponse.builder()
                .factoryId(factorySnapshot.getFactory().getId())
                .factoryName(factorySnapshot.getFactory().getFactoryName())
                .warehouseId(warehouseSnapshot.getWarehouse().getId())
                .warehouseName(warehouseSnapshot.getWarehouse().getWarehouseName())
                .quantity(allocation.getQuantity())
                .costPerUnit(routeSnapshot.getCostPerUnit())
                .totalCost(totalCost)
                .build();
    }

    private InitialSolution getResponseSolution(
            AlgorithmType algorithm,
            InitialSolution initialSolution,
            InitialSolution optimizedSolution) {

        if (algorithm == AlgorithmType.VAM) {
            return optimizedSolution;
        }

        return initialSolution;
    }
}
