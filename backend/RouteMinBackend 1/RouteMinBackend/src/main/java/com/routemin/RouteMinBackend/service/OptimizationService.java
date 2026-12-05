package com.routemin.RouteMinBackend.service;

import com.routemin.RouteMinBackend.dto.response.GenerateOptimizationResponse;
import com.routemin.RouteMinBackend.dto.request.GenerateOptimizationRequest;

public interface OptimizationService {

    GenerateOptimizationResponse optimize(GenerateOptimizationRequest request);
}
