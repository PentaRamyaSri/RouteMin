package com.routemin.RouteMinBackend.dto;

import java.time.LocalDate;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserInfoResponseDto {

    private Long userId;
    private String email;
    private String fullName;

    private String planType;
    private String subscriptionStatus;

    private LocalDate subscriptionStartDate;
    private LocalDate subscriptionEndDate;

    private Integer monthlyCredits;
    private Integer extraCredits;
    private Integer availableCredits;
    private LocalDate topUpStartDate;

    private LocalDate topUpEndDate;

    private Boolean topUpActive;
}