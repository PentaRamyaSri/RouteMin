package com.routemin.RouteMinBackend.dto;

import java.time.LocalDate;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DashboardSubscriptionDto {

    private String planName;

    private LocalDate subscriptionStartDate;
    private LocalDate subscriptionEndDate;

    private LocalDate currentPeriodStart;
    private LocalDate currentPeriodEnd;

    private Integer monthlyCredits;
    private Integer monthlyUsed;
    private Integer monthlyRemaining;

    private Integer topUpCredits;
    private Integer topUpUsed;
    private Integer topUpRemaining;

    private Integer totalUsedCredits;
    private Integer totalRemainingCredits;
}
