package com.routemin.RouteMinBackend.service;

import com.routemin.RouteMinBackend.dto.response.OptimizationDetailsResponse;
import com.routemin.RouteMinBackend.dto.response.OptimizationSummaryResponse;

import java.util.List;

public interface OptimizationHistoryService {

    List<OptimizationSummaryResponse> getAllOptimizations();
    OptimizationDetailsResponse getOptimizationDetails(Long optimizationRunId);
    void deleteOptimization(Long optimizationRunId);
}
