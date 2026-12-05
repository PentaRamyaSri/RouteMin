package com.routemin.RouteMinBackend.engine.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransportationProblem {

    private List<Long> factoryIds;
    private List<Long> warehouseIds;

    private BigDecimal[] supply;
    private BigDecimal[] demand;
    private BigDecimal[][] costMatrix;

     // true if user marked route unavailable
    private boolean[][] restrictedRoutes;


    public int getFactoryCount() {
        return factoryIds.size();
    }

    public int getWarehouseCount() {
        return warehouseIds.size();
    }
}
