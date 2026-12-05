package com.routemin.RouteMinBackend.serviceImpl;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.routemin.RouteMinBackend.dto.AlgorithmUsageDto;
import com.routemin.RouteMinBackend.dto.CostTrendDto;
import com.routemin.RouteMinBackend.dto.DashboardResponseDto;
import com.routemin.RouteMinBackend.dto.DashboardSubscriptionDto;
import com.routemin.RouteMinBackend.dto.DashboardSummaryDto;
import com.routemin.RouteMinBackend.dto.LatestOptimizationDto;
import com.routemin.RouteMinBackend.dto.RecentAuditLogDto;
import com.routemin.RouteMinBackend.entity.Register;
import com.routemin.RouteMinBackend.entity.Subscription;
import com.routemin.RouteMinBackend.enums.AlgorithmType;
import com.routemin.RouteMinBackend.repository.AuditLogRepository;
import com.routemin.RouteMinBackend.repository.FactoryRepository;
import com.routemin.RouteMinBackend.repository.OptimizationRunRepository;
import com.routemin.RouteMinBackend.repository.WarehouseRepository;
import com.routemin.RouteMinBackend.service.CurrentUserService;
import com.routemin.RouteMinBackend.service.DashboardService;
import com.routemin.RouteMinBackend.service.SubscriptionService;
import com.routemin.RouteMinBackend.service.SubscriptionUsageService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class DashboardServiceImpl implements DashboardService {

    private final FactoryRepository factoryRepository;
    private final WarehouseRepository warehouseRepository;
    private final OptimizationRunRepository optimizationRunRepository;
    private final AuditLogRepository auditLogRepository;
    private final CurrentUserService currentUserService;
    private final SubscriptionService subscriptionService;
    private final SubscriptionUsageService subscriptionUsageService;
    @Override
    public DashboardResponseDto getDashboard() {

        final Register currentUser = currentUserService.getCurrentUser();

        log.info("Loading dashboard for user : {}", currentUser.getRegId());

        final DashboardResponseDto response = DashboardResponseDto.builder()
                .summary(buildSummary(currentUser))
                .latestOptimization(buildLatestOptimization(currentUser))
                
                .costTrend(buildCostTrend(currentUser))
                .algorithmUsage(buildAlgorithmUsage(currentUser))
                .recentAuditLogs(buildRecentAuditLogs(currentUser))
                .subscription(buildSubscription())
                .build();

        log.info("Dashboard loaded successfully for user : {}", currentUser.getRegId());

        return response;
    }

 
//     * Builds dashboard summary.
  
    private DashboardSummaryDto buildSummary(Register currentUser) {

        final long factoryCount =
                factoryRepository.countByCreatedBy(currentUser);

        final long warehouseCount =
                warehouseRepository.countByCreatedBy(currentUser);

        final long optimizationCount =
                optimizationRunRepository.countByCreatedByAndDeletedFalse(currentUser);

        final BigDecimal totalSavings =
                optimizationRunRepository.getTotalSavings(currentUser);

        final BigDecimal totalOptimalCost =
                optimizationRunRepository.getTotalOptimizedCost(currentUser);

        return DashboardSummaryDto.builder()
                .factoryCount(factoryCount)
                .warehouseCount(warehouseCount)
                .optimizationCount(optimizationCount)
                .totalSavings(totalSavings)
                .totalOptimalCost(totalOptimalCost)
                .build();
    }


//     Returns latest optimization.
   
    private LatestOptimizationDto buildLatestOptimization(Register currentUser) {

        return optimizationRunRepository
                .findTopByCreatedByAndDeletedFalseOrderByCreatedAtDesc(currentUser)

                .map(run -> LatestOptimizationDto.builder()
                	   
                        .runName(run.getRunName())
                        .algorithm(run.getAlgorithm())
                        .status(run.getStatus())
                        .optimizedCost(run.getOptimizedCost())
                        .totalSavings(run.getTotalSavings())
                        .createdAt(run.getCreatedAt())
                        .runId(run.getId())
                        .build())

                .orElseGet(() -> LatestOptimizationDto.builder().build());

    }


//      Returns last five optimization runs.
  
    private List<CostTrendDto> buildCostTrend(Register currentUser) {

        return optimizationRunRepository
                .findTop5ByCreatedByAndDeletedFalseOrderByCreatedAtDesc(currentUser)
                .stream()
                .map(run -> CostTrendDto.builder()
                        .runName(run.getRunName())
                        .baselineCost(run.getBaselineCost())
                        .optimizedCost(run.getOptimizedCost())
                        .build())
                .collect(Collectors.toList());

    }

//Returns algorithm usage statistics.

    private List<AlgorithmUsageDto> buildAlgorithmUsage(Register currentUser) {

        final List<Object[]> results =
                optimizationRunRepository.getAlgorithmUsage(currentUser);

        return results.stream()
                .map(result -> AlgorithmUsageDto.builder()
                        .algorithm((AlgorithmType) result[0])
                        .count((Long) result[1])
                        .build())
                .collect(Collectors.toList());

    }

  
//      Returns latest five audit logs.

    private List<RecentAuditLogDto> buildRecentAuditLogs(Register currentUser) {

        return auditLogRepository
                .findTop5ByUserOrderByCreatedAtDesc(currentUser)
                .stream()
                .map(log -> RecentAuditLogDto.builder()
                        .actionType(log.getActionType())
                        .entityName(log.getEntityName())
                        .remarks(log.getRemarks())
                        .createdAt(log.getCreatedAt())
                        .build())
                .collect(Collectors.toList());

    }
    private DashboardSubscriptionDto buildSubscription() {

        Subscription subscription =
                subscriptionService.getCurrentSubscription();

        Integer monthlyCredits =
                subscription.getPlan().getMonthlyCredits();

        DashboardSubscriptionDto.DashboardSubscriptionDtoBuilder builder =
                DashboardSubscriptionDto.builder()
                        .planName(subscription.getPlan().getPlanName())
                        .subscriptionStartDate(subscription.getStartDate())
                        .subscriptionEndDate(subscription.getEndDate())
                        
                        .monthlyCredits(monthlyCredits)
                        .monthlyUsed(0)
                        .monthlyRemaining(monthlyCredits)
                        .topUpCredits(0)
                        .topUpUsed(0)
                        .topUpRemaining(0)
                        .totalUsedCredits(0)
                        .totalRemainingCredits(monthlyCredits);

        subscriptionUsageService.getCurrentUsageIfExists()
                .ifPresent(usage -> {

                    String[] period =
                            usage.getPeriod().split(" - ");

                    int monthlyUsed =
                            usage.getMonthlyUsed();

                    int monthlyRemaining =
                            usage.getMonthlyCredits()
                                    - monthlyUsed;

                    int topUpCredits =
                            usage.getTopUpCredits();

                    int topUpUsed =
                            usage.getTopUpUsed();

                    int topUpRemaining =
                            topUpCredits - topUpUsed;

                    builder
                            .currentPeriodStart(
                                    LocalDate.parse(period[0])
                            )
                            .currentPeriodEnd(
                                    LocalDate.parse(period[1])
                            )
                            .monthlyCredits(
                                    usage.getMonthlyCredits()
                            )
                            .monthlyUsed(monthlyUsed)
                            .monthlyRemaining(monthlyRemaining)
                            .topUpCredits(topUpCredits)
                            .topUpUsed(topUpUsed)
                            .topUpRemaining(topUpRemaining)
                            .totalUsedCredits(
                                    monthlyUsed + topUpUsed
                            )
                            .totalRemainingCredits(
                                    monthlyRemaining + topUpRemaining
                            );
                });

        return builder.build();
    }
}