package com.routemin.RouteMinBackend.dto;

import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ReportResponse {

    private Long reportId;

    private Long optimizationRunId;

    private String runName;

    private String algorithm;

    private String fileName;

    private LocalDateTime generatedAt;

    private String generatedBy;

}