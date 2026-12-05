package com.routemin.RouteMinBackend.repository;

import com.routemin.RouteMinBackend.entity.OptimizationRun;
import com.routemin.RouteMinBackend.entity.Register;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface OptimizationRunRepository extends JpaRepository<OptimizationRun, Long> {

	Optional<OptimizationRun> findByIdAndDeletedFalse(Long id);

	List<OptimizationRun> findByCreatedByAndDeletedFalseOrderByCreatedAtDesc(Register createdBy);

	long countByCreatedByAndDeletedFalse(Register createdBy);

	Optional<OptimizationRun> findTopByCreatedByAndDeletedFalseOrderByCreatedAtDesc(Register createdBy);
	
	Optional<OptimizationRun> findByIdAndCreatedBy(Long id, Register createdBy);

	List<OptimizationRun> findTop5ByCreatedByAndDeletedFalseOrderByCreatedAtDesc(Register createdBy);
	@Query("""
			SELECT COALESCE(SUM(o.totalSavings), 0)
			FROM OptimizationRun o
			WHERE o.createdBy = :user
			AND o.deleted = false
			""")
			BigDecimal getTotalSavings(@Param("user") Register user);

			@Query("""
			SELECT COALESCE(SUM(o.optimizedCost), 0)
			FROM OptimizationRun o
			WHERE o.createdBy = :user
			AND o.deleted = false
			""")
			BigDecimal getTotalOptimizedCost(@Param("user") Register user);

			@Query("""
			SELECT o.algorithm, COUNT(o)
			FROM OptimizationRun o
			WHERE o.createdBy = :user
			AND o.deleted = false
			GROUP BY o.algorithm
			""")
			List<Object[]> getAlgorithmUsage(@Param("user") Register user);
}

