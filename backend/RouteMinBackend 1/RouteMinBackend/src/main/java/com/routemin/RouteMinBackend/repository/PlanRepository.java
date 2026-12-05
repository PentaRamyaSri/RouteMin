package com.routemin.RouteMinBackend.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.routemin.RouteMinBackend.entity.Plan;
import com.routemin.RouteMinBackend.enums.PlanType;

public interface PlanRepository
        extends JpaRepository<Plan, Long> {

    Optional<Plan> findByPlanType(PlanType planType);
    
    
    Boolean existsByPlanType(PlanType type);
}