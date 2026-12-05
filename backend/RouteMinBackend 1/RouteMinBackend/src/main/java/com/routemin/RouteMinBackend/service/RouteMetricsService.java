package com.routemin.RouteMinBackend.service;

import java.math.BigDecimal;

public interface RouteMetricsService {

    BigDecimal calculateDistanceKm(
            BigDecimal sourceLat, BigDecimal sourceLon,
            BigDecimal destinationLat, BigDecimal destinationLon);

    BigDecimal calculateEstimatedTimeHours(BigDecimal distanceKm);
}
