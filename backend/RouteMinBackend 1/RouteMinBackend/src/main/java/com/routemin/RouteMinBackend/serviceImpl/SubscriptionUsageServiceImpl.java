package com.routemin.RouteMinBackend.serviceImpl;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.Optional;
import com.routemin.RouteMinBackend.entity.Plan;
import com.routemin.RouteMinBackend.enums.AlgorithmType;
import com.routemin.RouteMinBackend.exception.AlgorithmNotAllowedException;
import com.routemin.RouteMinBackend.exception.InsufficientCreditsException;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.routemin.RouteMinBackend.entity.Subscription;
import com.routemin.RouteMinBackend.entity.SubscriptionUsage;
import com.routemin.RouteMinBackend.enums.PlanType;
import com.routemin.RouteMinBackend.repository.SubscriptionUsageRepository;
import com.routemin.RouteMinBackend.service.SubscriptionService;
import com.routemin.RouteMinBackend.service.SubscriptionUsageService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SubscriptionUsageServiceImpl
        implements SubscriptionUsageService {

    private final SubscriptionUsageRepository usageRepository;

    private final SubscriptionService subscriptionService;


    @Override
    @Transactional
    public SubscriptionUsage getCurrentUsage() {

        Subscription subscription =
                subscriptionService.getCurrentSubscription();

        LocalDate subscriptionStart =
                subscription.getStartDate();

        LocalDate today =
                LocalDate.now();

        long monthsPassed =
                java.time.temporal.ChronoUnit.MONTHS.between(
                        subscriptionStart.withDayOfMonth(1),
                        today.withDayOfMonth(1)
                );

        LocalDate periodStart =
                subscriptionStart.plusMonths(monthsPassed);

        if (today.isBefore(periodStart)) {
            periodStart = periodStart.minusMonths(1);
        }

        LocalDate periodEnd =
                periodStart
                        .plusMonths(1)
                        .minusDays(1);

        String period =
                periodStart + " - " + periodEnd;

        // Important: lambda requires effectively final variable
        final LocalDate finalPeriodStart = periodStart;

        return usageRepository
                .findBySubscriptionIdAndPeriod(
                        subscription.getId(),
                        period
                )
                .orElseGet(() ->
                        createUsage(
                                subscription,
                                finalPeriodStart
                        )
                );
    }
    @Override
    @Transactional
    public void consumeRunCredit(AlgorithmType algorithm) {

        Subscription subscription = subscriptionService.getCurrentSubscription();
        validateAlgorithmAccess(subscription, algorithm);

        SubscriptionUsage usage =
                getCurrentUsage();

        /*
         * Consume monthly credits first.
         */
        if (usage.getMonthlyUsed()
                < usage.getMonthlyCredits()) {

            usage.setMonthlyUsed(
                    usage.getMonthlyUsed() + 1
            );

            usageRepository.save(usage);

            return;
        }

        /*
         * Monthly credits exhausted.
         * Consume TOP_UP credits.
         */
        if (usage.getTopUpUsed()
                < usage.getTopUpCredits()) {

            usage.setTopUpUsed(
                    usage.getTopUpUsed() + 1
            );

            usageRepository.save(usage);

            return;
        }

        // 3. Both monthly and TOP_UP credits exhausted

        if (subscription.getPlan().getPlanType()
                == PlanType.FREE) {

            throw new InsufficientCreditsException(
                    "Your monthly credits are over. " +
                            "Upgrade to PREMIUM to get more credits."
            );
        }

        // PREMIUM user
        throw new InsufficientCreditsException(
                "Your monthly credits are exhausted. " +
                        "Purchase TOP_UP credits to continue."
        );
    }

    @Override
    @Transactional
    public void addTopUpCredits(int credits) {

        if (credits <= 0) {
            throw new IllegalArgumentException(
                    "TOP_UP credits must be greater than zero"
            );
        }

        Subscription subscription =
                subscriptionService.getCurrentSubscription();

        /*
         * TOP_UP is available only for PREMIUM users.
         */
        if (subscription.getPlan().getPlanType()
                != PlanType.PREMIUM) {

            throw new IllegalStateException(
                    "TOP_UP is available only for PREMIUM users"
            );
        }

        SubscriptionUsage usage =
                getCurrentUsage();

        
//          Add credits to the existing usage row.
      
        usage.setTopUpCredits(
                usage.getTopUpCredits() + credits
        );

        usageRepository.save(usage);
    }


    private SubscriptionUsage createUsage(
            Subscription subscription,
            LocalDate periodStart) {

        LocalDate periodEnd =
                periodStart
                        .plusMonths(1)
                        .minusDays(1);

        String period =
                periodStart + " - " + periodEnd;

        SubscriptionUsage usage =
                new SubscriptionUsage();

        usage.setSubscription(subscription);
        usage.setPeriod(period);

        usage.setMonthlyCredits(
                subscription.getPlan().getMonthlyCredits()
        );

        usage.setMonthlyUsed(0);

        usage.setTopUpCredits(0);

        usage.setTopUpUsed(0);

        return usageRepository.save(usage);
    }
    @Override
    @Transactional(readOnly = true)
    public Optional<SubscriptionUsage> getCurrentUsageIfExists() {

        Subscription subscription =
                subscriptionService.getCurrentSubscription();

        LocalDate subscriptionStart =
                subscription.getStartDate();

        LocalDate today =
                LocalDate.now();

        long monthsPassed =
                java.time.temporal.ChronoUnit.MONTHS.between(
                        subscriptionStart.withDayOfMonth(1),
                        today.withDayOfMonth(1)
                );

        LocalDate periodStart =
                subscriptionStart.plusMonths(monthsPassed);

        if (today.isBefore(periodStart)) {
            periodStart = periodStart.minusMonths(1);
        }

        LocalDate periodEnd =
                periodStart
                        .plusMonths(1)
                        .minusDays(1);

        String period =
                periodStart + " - " + periodEnd;

        return usageRepository.findBySubscriptionIdAndPeriod(
                subscription.getId(),
                period
        );
    }
    private void validateAlgorithmAccess(Subscription subscription, AlgorithmType algorithm) {

        Plan plan = subscription.getPlan();
        switch (algorithm) {
            case VAM:
                if (!Boolean.TRUE.equals(plan.getVam())) {
                    throw new AlgorithmNotAllowedException("VAM algorithm is not available for your current plan");
                }
                break;

            case NWCR:
            case LCM:
                // If these are available to every plan,
                // no restriction is required.
                break;

            default:
                throw new AlgorithmNotAllowedException(
                        "Unsupported optimization algorithm"
                );
        }
    }
}