package com.routemin.RouteMinBackend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name  = "optimization_allocations")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OptimizationAllocation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

     // Parent optimization run
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "optimization_run_id", nullable = false)
    private OptimizationRun optimizationRun;


     // Factory snapshot used during optimization
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "factory_snapshot_id", nullable = false)
    private OptimizationFactorySnapshot factorySnapshot;


     // Warehouse snapshot used during optimization
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "warehouse_snapshot_id", nullable = false)
    private OptimizationWarehouseSnapshot warehouseSnapshot;

     // Quantity allocated on this route
    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal allocatedQuantity;

     // Cost per unit at optimization time
    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal costPerUnit;

     // allocatedQuantity × costPerUnit
    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal allocationCost;

     // Distance stored at optimization time
    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal distanceKm;

     // Estimated transportation time
    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal estimatedTimeHours;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        createdAt = LocalDateTime.now();
    }
}
