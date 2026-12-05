package com.routemin.RouteMinBackend.dto;

import com.routemin.RouteMinBackend.enums.AlgorithmType;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AlgorithmUsageDto {

	private AlgorithmType algorithm;

	private Long count;

}