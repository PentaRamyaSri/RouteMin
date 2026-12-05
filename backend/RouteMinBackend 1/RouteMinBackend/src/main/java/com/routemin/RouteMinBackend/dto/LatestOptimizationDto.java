package com.routemin.RouteMinBackend.dto;

import com.routemin.RouteMinBackend.enums.AlgorithmType;
import com.routemin.RouteMinBackend.enums.OptimizationStatus;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LatestOptimizationDto {
	private  Long runId;
	private String runName;

	private AlgorithmType algorithm;

	private OptimizationStatus status;

	private BigDecimal optimizedCost;

	private BigDecimal totalSavings;

	private LocalDateTime createdAt;

}
