package com.routemin.RouteMinBackend.service;

import com.routemin.RouteMinBackend.dto.response.OptimizationMatrixResponse;

public interface OptimizationMatrixService {

    OptimizationMatrixResponse getOptimizationMatrix(Long optimizationRunId);
}
