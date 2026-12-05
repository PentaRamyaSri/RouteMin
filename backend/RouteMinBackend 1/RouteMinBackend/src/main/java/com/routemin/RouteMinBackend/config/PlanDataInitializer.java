package com.routemin.RouteMinBackend.config;

import java.math.BigDecimal;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.routemin.RouteMinBackend.entity.Plan;
import com.routemin.RouteMinBackend.enums.PlanType;
import com.routemin.RouteMinBackend.repository.PlanRepository;

@Configuration
public class PlanDataInitializer {
 
    @Bean
    CommandLineRunner initializePlans(PlanRepository planRepository) {
 
        return args -> {
 
            createFreePlan(planRepository);
            createPremiumPlan(planRepository);
            createTopUpPlan(planRepository);
        };
    }
 
    private void createFreePlan(PlanRepository repo) {
 
        if (repo.existsByPlanType(PlanType.FREE)) {
            return;
        }
 
        Plan plan = new Plan();
 
        plan.setPlanName("FREE");
        plan.setPlanType(PlanType.FREE);
        plan.setMonthlyCredits(5);
        plan.setExtraCredits(0);
        plan.setVam(false);
        plan.setOptimal(false);
        plan.setPrice(BigDecimal.ZERO);
 
        repo.save(plan);
    }
 
    private void createPremiumPlan(PlanRepository repo) {
 
        if (repo.existsByPlanType(PlanType.PREMIUM)) {
            return;
        }
 
        Plan plan = new Plan();
 
        plan.setPlanName("PREMIUM");
        plan.setPlanType(PlanType.PREMIUM);
        plan.setDuration("12");
        plan.setMonthlyCredits(30);
        plan.setExtraCredits(0);
        plan.setVam(true);
        plan.setOptimal(true);
        plan.setPrice(new BigDecimal("499"));
 
        repo.save(plan);
    }
 
    private void createTopUpPlan(PlanRepository repo) {
 
        if (repo.existsByPlanType(PlanType.TOP_UP)) {
            return;
        }
 
        Plan plan = new Plan();
 
        plan.setPlanName("TOP UP");
        plan.setPlanType(PlanType.TOP_UP);
        plan.setDuration("1");
        plan.setMonthlyCredits(20);
        plan.setExtraCredits(0);
        plan.setVam(true);
        plan.setOptimal(true);
        plan.setPrice(new BigDecimal("99"));
 
        repo.save(plan);
    }
}
