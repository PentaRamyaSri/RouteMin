package com.routemin.RouteMinBackend.dto;

import java.math.BigDecimal;

import com.routemin.RouteMinBackend.entity.WarehouseStatus;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class WarehouseRequestDto {

    @NotBlank(message = "Warehouse code is required")
    @Size(max = 20, message = "Warehouse code cannot exceed 20 characters")
    private String warehouseCode;

    @NotBlank(message = "Registration number is required")
    @Size(max = 50, message = "Registration number cannot exceed 50 characters")
    private String registrationNumber;

    @NotBlank(message = "Warehouse name is required")
    @Size(max = 150, message = "Warehouse name cannot exceed 150 characters")
    private String warehouseName;

    @NotBlank(message = "Warehouse type is required")
    @Size(max = 50, message = "Warehouse type cannot exceed 50 characters")
    private String warehouseType;

    @NotBlank(message = "Address is required")
    private String address;

    @NotBlank(message = "Country is required")
    @Size(max = 100, message = "Country cannot exceed 100 characters")
    private String country = "India";

    @NotNull(message = "Latitude is required")
    @DecimalMin(value = "-90.0", message = "Latitude must be greater than or equal to -90")
    @DecimalMax(value = "90.0", message = "Latitude must be less than or equal to 90")
    private BigDecimal latitude;

    @NotNull(message = "Longitude is required")
    @DecimalMin(value = "-180.0", message = "Longitude must be greater than or equal to -180")
    @DecimalMax(value = "180.0", message = "Longitude must be less than or equal to 180")
    private BigDecimal longitude;

    @NotNull(message = "Maximum storage capacity is required")
    @DecimalMin(value = "0.01", message = "Maximum storage capacity must be greater than 0")
    private BigDecimal maximumStorageCapacity;

    @NotNull(message = "Status is required")
    private WarehouseStatus status = WarehouseStatus.ACTIVE;

}