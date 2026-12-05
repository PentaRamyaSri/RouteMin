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
public class MatrixWarehouseResponse {
    private Long warehouseId;

    private String warehouseName;

    private BigDecimal demand;
}
