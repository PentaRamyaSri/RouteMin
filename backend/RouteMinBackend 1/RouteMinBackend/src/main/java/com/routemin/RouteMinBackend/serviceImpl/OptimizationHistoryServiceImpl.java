package com.routemin.RouteMinBackend.serviceImpl;

import com.routemin.RouteMinBackend.dto.response.AllocationDetailsResponse;
import com.routemin.RouteMinBackend.dto.response.OptimizationDetailsResponse;
import com.routemin.RouteMinBackend.dto.response.OptimizationSummaryResponse;
import com.routemin.RouteMinBackend.entity.ActionType;
import com.routemin.RouteMinBackend.entity.OptimizationAllocation;
import com.routemin.RouteMinBackend.entity.OptimizationRun;
import com.routemin.RouteMinBackend.entity.Register;
import com.routemin.RouteMinBackend.exception.ResourceNotFoundException;
import com.routemin.RouteMinBackend.repository.OptimizationAllocationRepository;
import com.routemin.RouteMinBackend.repository.OptimizationRunRepository;
import com.routemin.RouteMinBackend.service.OptimizationHistoryService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class OptimizationHistoryServiceImpl implements OptimizationHistoryService {

    private final OptimizationRunRepository optimizationRunRepository;
    private final OptimizationAllocationRepository optimizationAllocationRepository;
    private final AuditLogServiceImpl auditLogService;
    private final CurrentUserServiceImpl currentUserService;

    @Override
    public List<OptimizationSummaryResponse> getAllOptimizations() {
    	
    	Register user = currentUserService.getCurrentUser();

        return optimizationRunRepository
                .findByCreatedByAndDeletedFalseOrderByCreatedAtDesc(user)
                .stream()
                .map(this::mapOptimizationSummary)
                .toList();
    }

    @Override
    public OptimizationDetailsResponse getOptimizationDetails(
            Long optimizationRunId) {
    	
    	Register user = currentUserService.getCurrentUser();

    	OptimizationRun optimizationRun =
                optimizationRunRepository
                        .findByIdAndCreatedBy(optimizationRunId, user)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Optimization run not found for the current user with ID: "
                                                + optimizationRunId
                                ));
        

    	List<AllocationDetailsResponse> allocations =
                optimizationAllocationRepository
                        .findByOptimizationRun(optimizationRun)
                        .stream()
                        .map(this::mapAllocation)
                        .toList();

    	 return mapOptimizationDetails(
    	            optimizationRun,
    	            allocations
    	    );
    }

    @Override
    public void deleteOptimization(Long optimizationRunId) {

        OptimizationRun optimizationRun =
                getOptimizationRun(optimizationRunId);
 
        optimizationRun.setDeleted(true);
        
        Register user = currentUserService.getCurrentUser();
        
        auditLogService.logActivity(
                user.getRegId(),
                ActionType.DELETED,
                "Optimization History",
                optimizationRun.getId(),
                "Optimization Record Deleted");
        optimizationRunRepository.save(optimizationRun);
    }

    private OptimizationRun getOptimizationRun(Long optimizationRunId) {

        return optimizationRunRepository.findByIdAndDeletedFalse(optimizationRunId)
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Optimization Run not found with id: " + optimizationRunId
                        )
                );
    }

    private OptimizationSummaryResponse mapOptimizationSummary(
            OptimizationRun optimizationRun) {

        return OptimizationSummaryResponse.builder()
                .optimizationRunId(optimizationRun.getId())
                .runName(optimizationRun.getRunName())
                .algorithm(optimizationRun.getAlgorithm())
                .optimizedCost(optimizationRun.getOptimizedCost())
                .totalSavings(optimizationRun.getTotalSavings())
                .status(optimizationRun.getStatus())
                .createdAt(optimizationRun.getCreatedAt())
                .build();
    }

    private OptimizationDetailsResponse mapOptimizationDetails(
            OptimizationRun optimizationRun,
            List<AllocationDetailsResponse> allocations) {

        return OptimizationDetailsResponse.builder()
                .optimizationRunId(optimizationRun.getId())
                .runName(optimizationRun.getRunName())
                .algorithm(optimizationRun.getAlgorithm())
                .initialCost(optimizationRun.getBaselineCost())
                .optimizedCost(optimizationRun.getOptimizedCost())
                .totalSavings(optimizationRun.getTotalSavings())
                .executionTimeMs(optimizationRun.getExecutionTimeMs())
                .status(optimizationRun.getStatus())
                .createdAt(optimizationRun.getCreatedAt())
                .allocations(allocations)
                .build();
    }

    private AllocationDetailsResponse mapAllocation(
            OptimizationAllocation allocation) {

        return AllocationDetailsResponse.builder()
                .factoryId(
                        allocation.getFactorySnapshot()
                                .getFactory()
                                .getId())
                .factoryName(
                        allocation.getFactorySnapshot()
                                .getFactory()
                                .getFactoryName())
                .warehouseId(
                        allocation.getWarehouseSnapshot()
                                .getWarehouse()
                                .getId())
                .warehouseName(
                        allocation.getWarehouseSnapshot()
                                .getWarehouse()
                                .getWarehouseName())
                .allocatedQuantity(
                        allocation.getAllocatedQuantity())
                .costPerUnit(
                        allocation.getCostPerUnit())
                .allocationCost(
                        allocation.getAllocationCost())
                .distanceKm(
                        allocation.getDistanceKm())
                .estimatedTimeHours(
                        allocation.getEstimatedTimeHours())
                .build();
    }
}
