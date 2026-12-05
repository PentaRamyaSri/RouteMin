package com.routemin.RouteMinBackend.controller;

import com.routemin.RouteMinBackend.dto.response.GenerateOptimizationResponse;
import com.routemin.RouteMinBackend.dto.request.GenerateOptimizationRequest;
import com.routemin.RouteMinBackend.service.OptimizationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/optimization")
@RequiredArgsConstructor
public class OptimizationController {

    private final OptimizationService optimizationService;

    @PostMapping("/generate")
    public ResponseEntity<GenerateOptimizationResponse> generateOptimization(
            @Valid @RequestBody GenerateOptimizationRequest request) {

        GenerateOptimizationResponse response =
                optimizationService.optimize(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }
}
