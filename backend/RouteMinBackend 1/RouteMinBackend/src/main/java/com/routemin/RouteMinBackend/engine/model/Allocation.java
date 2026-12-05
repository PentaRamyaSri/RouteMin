package com.routemin.RouteMinBackend.engine.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Allocation {

    private int factoryIndex;
    private int warehouseIndex;
//    private Long factoryId;
//    private Long warehouseId;
    private BigDecimal quantity;
}
