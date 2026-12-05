

package com.routemin.RouteMinBackend.dto;

import java.time.LocalDate;

import lombok.Getter;

@Getter
public class SubscriptionUsageResponse {

    private Long usageId;

    private LocalDate periodStart;

    private LocalDate periodEnd;

    private Integer monthlyCredits;

    private Integer monthlyUsed;

    private Integer topUpCredits;

    private Integer topUpUsed;

    private Integer monthlyRemaining;

    private Integer topUpRemaining;

    private Integer totalRemaining;

    public SubscriptionUsageResponse(
            Long usageId,
            LocalDate periodStart,
            LocalDate periodEnd,
            Integer monthlyCredits,
            Integer monthlyUsed,
            Integer topUpCredits,
            Integer topUpUsed,
            Integer monthlyRemaining,
            Integer topUpRemaining,
            Integer totalRemaining) {

        this.usageId = usageId;
        this.periodStart = periodStart;
        this.periodEnd = periodEnd;
        this.monthlyCredits = monthlyCredits;
        this.monthlyUsed = monthlyUsed;
        this.topUpCredits = topUpCredits;
        this.topUpUsed = topUpUsed;
        this.monthlyRemaining = monthlyRemaining;
        this.topUpRemaining = topUpRemaining;
        this.totalRemaining = totalRemaining;
    }
}