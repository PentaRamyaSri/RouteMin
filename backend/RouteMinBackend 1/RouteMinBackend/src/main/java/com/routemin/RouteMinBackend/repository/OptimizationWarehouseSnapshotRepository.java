package com.routemin.RouteMinBackend.repository;

import com.routemin.RouteMinBackend.entity.OptimizationRun;
import com.routemin.RouteMinBackend.entity.OptimizationWarehouseSnapshot;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OptimizationWarehouseSnapshotRepository extends JpaRepository<OptimizationWarehouseSnapshot, Long> {

    List<OptimizationWarehouseSnapshot> findByOptimizationRun(
            OptimizationRun optimizationRun);
}
