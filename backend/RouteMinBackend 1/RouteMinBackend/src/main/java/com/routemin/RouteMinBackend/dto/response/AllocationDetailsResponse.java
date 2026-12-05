package com.routemin.RouteMinBackend.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AllocationDetailsResponse {
    private Long factoryId;

    private String factoryName;

    private Long warehouseId;

    private String warehouseName;

    private BigDecimal allocatedQuantity;

    private BigDecimal costPerUnit;

    private BigDecimal allocationCost;

    private BigDecimal distanceKm;

    private BigDecimal estimatedTimeHours;
}
