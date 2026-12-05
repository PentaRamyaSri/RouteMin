package com.routemin.RouteMinBackend.controller;

import com.routemin.RouteMinBackend.dto.response.OptimizationMatrixResponse;
import com.routemin.RouteMinBackend.service.OptimizationMatrixService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/optimization")
@RequiredArgsConstructor
public class OptimizationMatrixController {

    private final OptimizationMatrixService optimizationMatrixService;

    @GetMapping("/{optimizationRunId}/matrix")
    public ResponseEntity<OptimizationMatrixResponse> getOptimizationMatrix(@PathVariable Long optimizationRunId) {

        OptimizationMatrixResponse response = optimizationMatrixService.getOptimizationMatrix(optimizationRunId);
        return ResponseEntity.ok(response);
    }
}
