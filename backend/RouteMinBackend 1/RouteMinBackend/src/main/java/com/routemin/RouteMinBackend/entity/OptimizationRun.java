package com.routemin.RouteMinBackend.entity;

import com.routemin.RouteMinBackend.enums.AlgorithmType;
import com.routemin.RouteMinBackend.enums.OptimizationStatus;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "optimization_runs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OptimizationRun {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String runName;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AlgorithmType algorithm;

    @Column(precision = 15, scale = 2)
    private BigDecimal baselineCost;

    @Column(precision = 15, scale = 2)
    private BigDecimal optimizedCost;

    @Column(precision = 15, scale = 2)
    private BigDecimal totalSavings;

    private Long executionTimeMs;

    @Enumerated(EnumType.STRING)
    private OptimizationStatus status;

    @Column(nullable = false)
    @Builder.Default
    private Boolean deleted = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by", nullable = false)
    private Register createdBy;

    private LocalDateTime createdAt;
}
