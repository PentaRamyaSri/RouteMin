package com.routemin.RouteMinBackend.repository;

import com.routemin.RouteMinBackend.entity.OptimizationAllocation;
import com.routemin.RouteMinBackend.entity.OptimizationRun;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OptimizationAllocationRepository extends JpaRepository<OptimizationAllocation, Long> {


     // Returns all allocations for a particular optimization run.
    List<OptimizationAllocation> findByOptimizationRun(OptimizationRun optimizationRun);

     // Returns all allocations using the optimization run id.
    List<OptimizationAllocation> findByOptimizationRunId(Long optimizationRunId);


     // Deletes all allocations belonging to a run.
    void deleteByOptimizationRun(OptimizationRun optimizationRun);
}
