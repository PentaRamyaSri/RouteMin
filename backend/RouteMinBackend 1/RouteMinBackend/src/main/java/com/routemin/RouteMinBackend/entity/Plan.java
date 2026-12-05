package com.routemin.RouteMinBackend.entity;

import java.math.BigDecimal;

import com.routemin.RouteMinBackend.enums.PlanType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "plan")
@Getter
@Setter
@NoArgsConstructor
public class Plan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "plan_name", nullable = false, length = 50)
    private String planName;

    @Enumerated(EnumType.STRING)
    @Column(name = "plan_type", nullable = false)
    private PlanType planType;

    @Column(name = "duration", length = 50)
    private String duration;

   
    @Column(name = "monthly_credits", nullable = false)
    private Integer monthlyCredits;

    @Column(name = "extra_credits", nullable = false)
    private Integer extraCredits;

    @Column(name = "vam", nullable = false)
    private Boolean vam;

    @Column(name = "optimal", nullable = false)
    private Boolean optimal;

   

    @Column(name = "price", nullable = false, precision = 12, scale = 2)
    private BigDecimal price;



	
}