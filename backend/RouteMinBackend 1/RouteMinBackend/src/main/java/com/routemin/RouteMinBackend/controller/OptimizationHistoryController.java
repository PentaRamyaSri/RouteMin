package com.routemin.RouteMinBackend.controller;

import com.routemin.RouteMinBackend.dto.response.OptimizationDetailsResponse;
import com.routemin.RouteMinBackend.dto.response.OptimizationSummaryResponse;
import com.routemin.RouteMinBackend.service.OptimizationHistoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/optimization")
@RequiredArgsConstructor
public class OptimizationHistoryController {

    private final OptimizationHistoryService optimizationHistoryService;

    @GetMapping
    public ResponseEntity<List<OptimizationSummaryResponse>> getAllOptimizations() {

        return ResponseEntity.ok(optimizationHistoryService.getAllOptimizations());
    }

    @GetMapping("/{optimizationRunId}")
    public ResponseEntity<OptimizationDetailsResponse> getOptimizationDetails(@PathVariable Long optimizationRunId) {

        return ResponseEntity.ok(optimizationHistoryService.getOptimizationDetails(optimizationRunId));
    }

    @DeleteMapping("/{optimizationRunId}")
    public ResponseEntity<Void> deleteOptimization(@PathVariable Long optimizationRunId) {

        optimizationHistoryService.deleteOptimization(optimizationRunId);
        return ResponseEntity.noContent().build();
    }
}
