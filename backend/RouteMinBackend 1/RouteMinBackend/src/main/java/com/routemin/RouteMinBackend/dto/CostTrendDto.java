package com.routemin.RouteMinBackend.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CostTrendDto {

	private String runName;

	private BigDecimal baselineCost;

	private BigDecimal optimizedCost;

}
