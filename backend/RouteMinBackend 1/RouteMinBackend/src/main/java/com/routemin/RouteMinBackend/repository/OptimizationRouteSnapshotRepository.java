package com.routemin.RouteMinBackend.repository;

import com.routemin.RouteMinBackend.entity.OptimizationRouteSnapshot;
import com.routemin.RouteMinBackend.entity.OptimizationRun;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OptimizationRouteSnapshotRepository extends JpaRepository<OptimizationRouteSnapshot, Long> {

    List<OptimizationRouteSnapshot> findByOptimizationRun(
            OptimizationRun optimizationRun);

}
