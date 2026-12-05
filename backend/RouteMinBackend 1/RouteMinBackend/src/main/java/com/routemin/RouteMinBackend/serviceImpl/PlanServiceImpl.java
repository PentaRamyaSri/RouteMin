package com.routemin.RouteMinBackend.serviceImpl;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.routemin.RouteMinBackend.entity.Plan;
import com.routemin.RouteMinBackend.enums.PlanType;
import com.routemin.RouteMinBackend.repository.PlanRepository;
import com.routemin.RouteMinBackend.service.PlanService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PlanServiceImpl implements PlanService {

    private final PlanRepository planRepository;

    @Override
    @Transactional(readOnly = true)
    public Plan getByType(PlanType planType) {

        return planRepository
                .findByPlanType(planType)
                .orElseThrow(() ->
                        new IllegalStateException(
                                "Plan not found: " + planType
                        )
                );
    }
}