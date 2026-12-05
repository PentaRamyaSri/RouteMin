package com.routemin.RouteMinBackend.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.routemin.RouteMinBackend.entity.FactoryStatus;

import lombok.Data;

@Data
public class FactoryResponseDto {

    private Long id;

    private String factoryCode;

    private String registrationNumber;

    private String factoryName;

    private String factoryType;

    private String address;

    private String country;

    private BigDecimal latitude;

    private BigDecimal longitude;

    private BigDecimal maximumSupplyCapacity;

    private FactoryStatus status;

    /**
     * Created User Details
     */
    private Long createdById;

    private String createdByName;

    private String createdByEmail;

    /**
     * Audit Fields
     */
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}