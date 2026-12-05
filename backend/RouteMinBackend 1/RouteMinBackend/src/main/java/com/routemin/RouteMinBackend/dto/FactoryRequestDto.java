package com.routemin.RouteMinBackend.dto;

import java.math.BigDecimal;

import com.routemin.RouteMinBackend.entity.FactoryStatus;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class FactoryRequestDto {

    @NotBlank(message = "Factory code is required")
    @Size(max = 20, message = "Factory code cannot exceed 20 characters")
    private String factoryCode;

    @NotBlank(message = "Registration number is required")
    @Size(max = 50, message = "Registration number cannot exceed 50 characters")
    private String registrationNumber;

    @NotBlank(message = "Factory name is required")
    @Size(max = 150, message = "Factory name cannot exceed 150 characters")
    private String factoryName;

    @NotBlank(message = "Factory type is required")
    @Size(max = 50, message = "Factory type cannot exceed 50 characters")
    private String factoryType;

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

    @NotNull(message = "Maximum supply capacity is required")
    @DecimalMin(value = "0.01", message = "Maximum supply capacity must be greater than 0")
    private BigDecimal maximumSupplyCapacity;

    @NotNull(message = "Status is required")
    private FactoryStatus status = FactoryStatus.ACTIVE;

}