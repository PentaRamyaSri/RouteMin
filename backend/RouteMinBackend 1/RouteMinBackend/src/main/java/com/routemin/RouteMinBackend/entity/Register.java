package com.routemin.RouteMinBackend.entity;

import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Entity
@Table(name = "registration")
@Data
public class Register {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "reg_id")
    private Long regId;

    @Column(name = "full_name", nullable = false, length = 100)
    private String fullName;

    @Column(name = "email", nullable = false, unique = true, length = 150)
    private String email;

    @Column(name = "mobile", unique = true, length = 15)
    private String mobile;

    @Column(name = "password", nullable = false, length = 255)
    private String password;
    @NotBlank(message = "State is required")
    private String state;

    @Column(name = "is_active", nullable = false)
    private Boolean isActive = true;

    // ===========================
    // Forgot Password Fields
    // ===========================

    @Column(name = "otp", length = 6)
    private String otp;

    @Column(name = "otp_expiry")
    private LocalDateTime otpExpiry;

    @Column(name = "otp_verified")
    private Boolean otpVerified = false;

    /**
     * One User -> Many Warehouses
     */
    @OneToMany(
            mappedBy = "createdBy",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY
    )
    @JsonManagedReference
    private List<Warehouse> warehouses;

    /**
     * One User -> Many Factories
     */
    @OneToMany(
            mappedBy = "createdBy",
            cascade = CascadeType.ALL,
            fetch = FetchType.LAZY
    )
    @JsonManagedReference
    private List<Factory> factories;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}