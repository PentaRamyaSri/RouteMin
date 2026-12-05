package com.routemin.RouteMinBackend.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.routemin.RouteMinBackend.entity.WarehouseStatus;

import lombok.Data;

@Data
public class WarehouseResponseDto {

    private Long id;

    private String warehouseCode;
private String registrationNumber;
    private String warehouseName;

    private String warehouseType;

    private String address;

    private String country;

    private BigDecimal latitude;

    private BigDecimal longitude;

    private BigDecimal maximumStorageCapacity;

    private WarehouseStatus status;


    // User who created warehouse
    private Long createdById;

    private String createdByName;

    private String createdByEmail;


    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;
}