package com.routemin.RouteMinBackend.dto;

import java.time.LocalDate;

import com.routemin.RouteMinBackend.enums.PlanType;
import com.routemin.RouteMinBackend.enums.SubscriptionStatus;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class SubscriptionResponse {

    private Long subscriptionId;

    private PlanType planType;

    private SubscriptionStatus status;

    private LocalDate startDate;

    private LocalDate endDate;

    private Integer monthlyCredits;

    private Boolean vam;


}