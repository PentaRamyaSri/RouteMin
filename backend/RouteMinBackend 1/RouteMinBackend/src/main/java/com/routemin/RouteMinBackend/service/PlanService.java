package com.routemin.RouteMinBackend.service;

import com.routemin.RouteMinBackend.entity.Plan;
import com.routemin.RouteMinBackend.enums.PlanType;

public interface PlanService {

    /*
     * Returns a plan by its type.
     *
     * Example:
     * FREE
     * PREMIUM
     * TOP_UP
     */
    Plan getByType(PlanType planType);
}