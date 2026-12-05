package com.routemin.RouteMinBackend.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DashboardResponseDto {

	private DashboardSummaryDto summary;
	private Long latestOptimizationId;
	private LatestOptimizationDto latestOptimization;

	private List<CostTrendDto> costTrend;

	private List<AlgorithmUsageDto> algorithmUsage;

	private List<RecentAuditLogDto> recentAuditLogs;
    private DashboardSubscriptionDto subscription;
}

