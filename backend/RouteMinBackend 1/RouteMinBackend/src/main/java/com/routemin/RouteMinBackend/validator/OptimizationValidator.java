package com.routemin.RouteMinBackend.validator;

import com.routemin.RouteMinBackend.dto.request.FactorySupplyRequest;
import com.routemin.RouteMinBackend.dto.request.GenerateOptimizationRequest;
import com.routemin.RouteMinBackend.dto.request.RouteCostRequest;
import com.routemin.RouteMinBackend.dto.request.WarehouseDemandRequest;
import com.routemin.RouteMinBackend.exception.BadRequestException;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

@Component
public class OptimizationValidator {

    public void validate(GenerateOptimizationRequest request) {
        validateFactories(request);
        validateWarehouses(request);
        validateRoutes(request);
    }

    private void validateFactories(GenerateOptimizationRequest request) {

        Set<Long> factoryIds = new HashSet<>();

        for (FactorySupplyRequest factory : request.getFactories()) {

            if (!factoryIds.add(factory.getFactoryId())) {

                throw new BadRequestException(
                        "Duplicate factory found : " + factory.getFactoryId()
                );
            }
        }
    }

    private void validateWarehouses(GenerateOptimizationRequest request) {

        Set<Long> warehouseIds = new HashSet<>();

        for (WarehouseDemandRequest warehouse : request.getWarehouses()) {

            if (!warehouseIds.add(warehouse.getWarehouseId())) {

                throw new BadRequestException(
                        "Duplicate warehouse found : " + warehouse.getWarehouseId()
                );
            }
        }
    }

    private void validateRoutes(GenerateOptimizationRequest request) {

        Set<String> routes = new HashSet<>();

        for (RouteCostRequest route : request.getRoutes()) {

            String key =
                    route.getFactoryId() + "-" + route.getWarehouseId();

            if (!routes.add(key)) {

                throw new BadRequestException(
                        "Duplicate route : " + key
                );
            }

            if (!Boolean.TRUE.equals(route.getRestricted())) {

                if (route.getCostPerUnit() == null) {

                    throw new BadRequestException(
                            "Transportation cost is required for route : "
                                    + key
                    );
                }

                if (route.getCostPerUnit().signum() < 0) {
                    throw new BadRequestException(
                            "Transportation cost cannot be negative."
                    );
                }
            }
        }
    }
}
