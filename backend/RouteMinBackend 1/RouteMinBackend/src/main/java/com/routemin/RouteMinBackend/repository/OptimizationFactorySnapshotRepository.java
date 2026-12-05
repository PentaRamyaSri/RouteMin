package com.routemin.RouteMinBackend.repository;

import com.routemin.RouteMinBackend.entity.OptimizationFactorySnapshot;
import com.routemin.RouteMinBackend.entity.OptimizationRun;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OptimizationFactorySnapshotRepository extends JpaRepository<OptimizationFactorySnapshot, Long> {

    List<OptimizationFactorySnapshot> findByOptimizationRun(OptimizationRun optimizationRun);
}
