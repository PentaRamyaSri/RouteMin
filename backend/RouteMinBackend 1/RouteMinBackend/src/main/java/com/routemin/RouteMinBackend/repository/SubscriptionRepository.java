package com.routemin.RouteMinBackend.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.routemin.RouteMinBackend.entity.Subscription;
import com.routemin.RouteMinBackend.enums.SubscriptionStatus;

import jakarta.persistence.LockModeType;

public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {

//     * Finds the latest ACTIVE subscription of the given user.
     
    Optional<Subscription> findFirstByUserRegIdAndStatusOrderByStartDateDesc(
            Long regId,
            SubscriptionStatus status
    );

  
//    Finds ACTIVE subscriptions and locks the selected database rows.

  
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
            SELECT s
            FROM Subscription s
            WHERE s.user.regId = :regId
              AND s.status = :status
            """)
    List<Subscription> findActiveSubscriptionsForUpdate(
            @Param("regId") Long regId,
            @Param("status") SubscriptionStatus status
    );
   
}