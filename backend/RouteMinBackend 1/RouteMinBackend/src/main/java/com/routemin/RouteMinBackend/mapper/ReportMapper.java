package com.routemin.RouteMinBackend.mapper;

import org.springframework.stereotype.Component;

import com.routemin.RouteMinBackend.dto.ReportResponse;
import com.routemin.RouteMinBackend.entity.Report;

@Component
public class ReportMapper {

    /**
     * Converts Report Entity into Response object.
     */
    public ReportResponse toResponse(Report report) {

        return ReportResponse.builder()
                .reportId(report.getId())
                .optimizationRunId(report.getOptimizationRun().getId())
                .runName(report.getOptimizationRun().getRunName())
                .algorithm(report.getOptimizationRun().getAlgorithm().name())
                .fileName(report.getFileName())
                .generatedAt(report.getGeneratedAt())
                .generatedBy(report.getGeneratedBy().getFullName())
                .build();

    }

}