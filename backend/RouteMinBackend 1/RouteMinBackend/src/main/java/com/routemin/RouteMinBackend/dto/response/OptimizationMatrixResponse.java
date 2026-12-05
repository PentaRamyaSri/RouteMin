package com.routemin.RouteMinBackend.dto.response;

import com.routemin.RouteMinBackend.enums.AlgorithmType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OptimizationMatrixResponse {

    private String runName;

    private AlgorithmType algorithm;

    private List<MatrixFactoryResponse> factories;

    private List<MatrixWarehouseResponse> warehouses;

    private List<MatrixRouteResponse> routes;
}
