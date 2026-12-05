package com.routemin.RouteMinBackend.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.routemin.RouteMinBackend.entity.Register;
import com.routemin.RouteMinBackend.entity.Report;

public interface ReportRepository extends JpaRepository<Report, Long> {

    List<Report> findAllByOrderByGeneratedAtDesc();

    List<Report> findByOptimizationRunId(Long optimizationRunId);

    Optional<Report> findFirstByOptimizationRunIdOrderByGeneratedAtDesc(Long optimizationRunId);

    boolean existsByOptimizationRunId(Long optimizationRunId);

    void deleteByOptimizationRunId(Long optimizationRunId);
    
        List<Report> findByGeneratedBy(Register generatedBy);

       
}


