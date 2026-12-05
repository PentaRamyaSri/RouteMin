package com.routemin.RouteMinBackend.dto;


	import lombok.*;

	import java.math.BigDecimal;

	@Getter
	@Setter
	@NoArgsConstructor
	@AllArgsConstructor
	@Builder
	public class DashboardSummaryDto {

	    private Long factoryCount;

	    private Long warehouseCount;

	    private Long optimizationCount;

	    private BigDecimal totalSavings;

	    private BigDecimal totalOptimalCost;

	}
