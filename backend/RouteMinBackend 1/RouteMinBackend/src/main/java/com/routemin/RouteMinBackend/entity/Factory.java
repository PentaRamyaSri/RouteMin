package com.routemin.RouteMinBackend.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "factories",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_factory_user_code", columnNames = {"created_by", "factory_code"}),
                @UniqueConstraint(name = "uk_factory_user_registration", columnNames = {"created_by", "registration_number"})
        }
)
@Data
public class Factory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "factory_code", nullable = false, length = 20)
    private String factoryCode;

    @Column(name = "registration_number", nullable = false, length = 50)
    private String registrationNumber;

    @Column(name = "factory_name", nullable = false, length = 150)
    private String factoryName;

    @Column(name = "factory_type", nullable = false, length = 50)
    private String factoryType;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String address;

    @Column(length = 100)
    private String country = "India";

    @Column(nullable = false, precision = 10, scale = 8)
    private BigDecimal latitude;

    @Column(nullable = false, precision = 11, scale = 8)
    private BigDecimal longitude;

    @Column(name = "maximum_supply_capacity", nullable = false, precision = 12, scale = 2)
    private BigDecimal maximumSupplyCapacity;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private FactoryStatus status = FactoryStatus.ACTIVE;

    /**
     * Many Factories -> One User
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
            name = "created_by",
            referencedColumnName = "reg_id",
            nullable = false
    )
    @JsonBackReference
    private Register createdBy;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}