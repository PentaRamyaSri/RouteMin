
package com.routemin.RouteMinBackend.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.routemin.RouteMinBackend.entity.Subscription;
import com.routemin.RouteMinBackend.entity.SubscriptionUsage;

public interface SubscriptionUsageRepository
        extends JpaRepository<SubscriptionUsage, Long> {
	   // Existing usage by subscription
    Optional<SubscriptionUsage> findBySubscriptionId(
            Long subscriptionId
    );


    Optional<SubscriptionUsage> findBySubscriptionIdAndPeriod(
            Long subscriptionId,
            String period
    );
	
}