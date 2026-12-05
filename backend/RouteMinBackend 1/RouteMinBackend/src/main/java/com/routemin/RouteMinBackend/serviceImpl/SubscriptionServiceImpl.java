package com.routemin.RouteMinBackend.serviceImpl;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.routemin.RouteMinBackend.exception.NoActiveSubscriptionException;

import com.routemin.RouteMinBackend.dto.UserInfoResponseDto;
import com.routemin.RouteMinBackend.entity.Plan;
import com.routemin.RouteMinBackend.entity.Register;
import com.routemin.RouteMinBackend.entity.Subscription;
import com.routemin.RouteMinBackend.entity.SubscriptionUsage;
import com.routemin.RouteMinBackend.enums.PlanType;
import com.routemin.RouteMinBackend.enums.SubscriptionStatus;
import com.routemin.RouteMinBackend.repository.PlanRepository;
import com.routemin.RouteMinBackend.repository.RegisterRepository;
import com.routemin.RouteMinBackend.repository.SubscriptionRepository;
import com.routemin.RouteMinBackend.repository.SubscriptionUsageRepository;
import com.routemin.RouteMinBackend.service.CurrentUserService;
import com.routemin.RouteMinBackend.service.PlanService;
import com.routemin.RouteMinBackend.service.SubscriptionService;

import jakarta.servlet.Registration;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SubscriptionServiceImpl
        implements SubscriptionService {

    private final SubscriptionRepository subscriptionRepository;
    private final SubscriptionUsageRepository subscriptionUsageRepository;
    private final PlanService planService;
    private final PlanRepository planRepository;
    private final CurrentUserService currentUserService;
    private final RegisterRepository registerRepository;
    @Override
    @Transactional
    public Subscription getCurrentSubscription() {

        Register user =
                currentUserService.getCurrentUser();

        return subscriptionRepository
                .findFirstByUserRegIdAndStatusOrderByStartDateDesc(
                        user.getRegId(),
                        SubscriptionStatus.ACTIVE
                )
                .orElseThrow(() ->
                        new NoActiveSubscriptionException(
                                "No active subscription found for the current user"
                        )
                );
    }
    @Override
    @Transactional
    public Subscription getSubscriptionByUser(Register user) {

        if (user == null || user.getRegId() == null) {
            throw new IllegalArgumentException("User is required");
        }

        return subscriptionRepository
                .findFirstByUserRegIdAndStatusOrderByStartDateDesc(
                        user.getRegId(),
                        SubscriptionStatus.ACTIVE
                )
                .orElseGet(() -> createFreeSubscription(user));
    }
    @Override
    @Transactional
    public Subscription createFreeSubscription(
            Register user) {

//         Registration should create FREE only once.
         
        return subscriptionRepository
                .findFirstByUserRegIdAndStatusOrderByStartDateDesc(
                        user.getRegId(),
                        SubscriptionStatus.ACTIVE
                )
                .orElseGet(() -> {

                    Plan freePlan =
                            planService.getByType(
                                    PlanType.FREE
                            );

                    Subscription subscription =
                            new Subscription();

                    subscription.setUser(user);

                    subscription.setPlan(freePlan);

                    subscription.setStatus(
                            SubscriptionStatus.ACTIVE
                    );

                    subscription.setStartDate(
                            LocalDate.now()
                    );

                    /*
                     * FREE does not expire.
                     */
                    subscription.setEndDate(null);

                    return subscriptionRepository.save(
                            subscription
                    );
                });
    }

    @Override
    @Transactional
    public Subscription activatePremium(
            Register user) {

       
//          Lock current active subscription rows.
         
//          This prevents two successful payment verification
//          requests from creating two PREMIUM subscriptions.
        
        List<Subscription> activeSubscriptions =
                subscriptionRepository
                        .findActiveSubscriptionsForUpdate(
                                user.getRegId(),
                                SubscriptionStatus.ACTIVE
                        );

        for (Subscription subscription
                : activeSubscriptions) {

            /*
             * PREMIUM cannot be activated twice.
             */
            if (subscription.getPlan().getPlanType()
                    == PlanType.PREMIUM) {

                throw new IllegalStateException(
                        "User already has an active PREMIUM subscription"
                );
            }

            /*
             * FREE becomes inactive.
             */
            subscription.setStatus(
                    SubscriptionStatus.INACTIVE
            );
        }

 
//     
    Plan premiumPlan =
            planService.getByType(
                    PlanType.PREMIUM
            );

    // Validate duration
    if (premiumPlan.getDuration() == null
            || premiumPlan.getDuration().isBlank()) {

        throw new IllegalStateException(
                "PREMIUM plan duration is not configured"
        );
    }

    // Convert "12 months" → 12
    long durationMonths;

    try {
        durationMonths = Long.parseLong(
                premiumPlan.getDuration()
                        .replaceAll("[^0-9]", "")
        );
    } catch (NumberFormatException e) {

        throw new IllegalStateException(
                "Invalid PREMIUM plan duration: "
                        + premiumPlan.getDuration()
        );
    }

    if (durationMonths <= 0) {

        throw new IllegalStateException(
                "PREMIUM plan duration must be greater than zero"
        );
    }

    // Start subscription
    LocalDate startDate =
            LocalDate.now();

    // Calculate end date
    LocalDate endDate =
            startDate
                    .plusMonths(durationMonths)
                    .minusDays(1);

        Subscription premiumSubscription =
                new Subscription();

        premiumSubscription.setUser(user);

        premiumSubscription.setPlan(
                premiumPlan
        );

        premiumSubscription.setStatus(
                SubscriptionStatus.ACTIVE
        );

        premiumSubscription.setStartDate(
                startDate
        );

        premiumSubscription.setEndDate(
                endDate
        );

        return subscriptionRepository.save(
                premiumSubscription
        );
    }
//    

    @Override
    @Transactional(readOnly = true)
    public UserInfoResponseDto getCurrentUserInfo(Long userId) {

        // 1. Get user
        Register user = registerRepository.findById(userId)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        // 2. Get active subscription
        Subscription subscription = subscriptionRepository
                .findFirstByUserRegIdAndStatusOrderByStartDateDesc(
                        userId,
                        SubscriptionStatus.ACTIVE
                )
                .orElse(null);

        // 3. No active subscription
        if (subscription == null) {

            return new UserInfoResponseDto(
                    user.getRegId(),
                    user.getEmail(),
                    user.getFullName(),
                    "FREE",
                    "ACTIVE",
                    null,
                    null,
                    0,
                    0,
                    0,
                    null,
                    null,
                    false
            );
        }

        // 4. Get plan
        Plan plan = subscription.getPlan();

        Integer monthlyCredits =
                plan != null && plan.getMonthlyCredits() != null
                        ? plan.getMonthlyCredits()
                        : 0;

        Integer extraCredits = 0;
        Integer availableCredits = monthlyCredits;

        // 5. Read existing usage ONLY
        // IMPORTANT:
        // This API does NOT create a usage row.
        SubscriptionUsage usage =
                subscriptionUsageRepository
                        .findBySubscriptionId(subscription.getId())
                        .orElse(null);

        LocalDate topUpStartDate = null;
        LocalDate topUpEndDate = null;
        Boolean topUpActive = false;

        if (usage != null) {

            // Remaining TOP-UP credits
            extraCredits =
                    usage.getTopUpCredits() - usage.getTopUpUsed();

            if (extraCredits < 0) {
                extraCredits = 0;
            }

            // Available credits
            availableCredits =
                    monthlyCredits + extraCredits;

            /*
             * Read period stored in subscription_usage.
             *
             * Example:
             * 2026-08-17 - 2026-09-16
             */
            String period = usage.getPeriod();

            if (period != null && period.contains(" - ")) {

                String[] dates = period.split(" - ");

                topUpStartDate =
                        LocalDate.parse(dates[0].trim());

                topUpEndDate =
                        LocalDate.parse(dates[1].trim());

                LocalDate today = LocalDate.now();

                topUpActive =
                        !today.isBefore(topUpStartDate)
                        && !today.isAfter(topUpEndDate)
                        && extraCredits > 0;
            }
        }

        // 6. Return response
        return new UserInfoResponseDto(
                user.getRegId(),
                user.getEmail(),
                user.getFullName(),

                plan != null && plan.getPlanType() != null
                        ? plan.getPlanType().name()
                        : "FREE",

                subscription.getStatus().name(),

                subscription.getStartDate(),
                subscription.getEndDate(),

                monthlyCredits,
                extraCredits,
                availableCredits,

                topUpStartDate,
                topUpEndDate,
                topUpActive
        );
    }
}