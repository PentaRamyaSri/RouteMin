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
public class MatrixRouteResponse {

    private Long factoryId;

    private Long warehouseId;

    private BigDecimal costPerUnit;

    private Boolean restricted;
}
