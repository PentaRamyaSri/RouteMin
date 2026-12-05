package com.routemin.RouteMinBackend.dto;

import java.time.LocalDate;

import com.routemin.RouteMinBackend.enums.PlanType;
import com.routemin.RouteMinBackend.enums.SubscriptionStatus;

import lombok.Data;

@Data
public class LoginResponseDto {

    private String token;

    private String tokenType;
    private Long userId;
    private String fullName;
    private String email;

    
    private PlanType planType;

    private SubscriptionStatus subscriptionStatus;

    private LocalDate subscriptionEndDate;

    private String message;
}
    
    
    
    

    