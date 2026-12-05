package com.routemin.RouteMinBackend.service;

import java.util.Optional;

import com.routemin.RouteMinBackend.entity.SubscriptionUsage;
import com.routemin.RouteMinBackend.enums.AlgorithmType;

public interface SubscriptionUsageService {

    /*
     * Returns the current month's usage record.
     */
    SubscriptionUsage getCurrentUsage();

    /*
     * Consumes one optimization run credit.
     */
    void consumeRunCredit(AlgorithmType algorithmType);

    /*
     * Adds TOP_UP credits to the current month's
     * existing usage record.
     */
    void addTopUpCredits(int credits);
    Optional<SubscriptionUsage> getCurrentUsageIfExists();
}