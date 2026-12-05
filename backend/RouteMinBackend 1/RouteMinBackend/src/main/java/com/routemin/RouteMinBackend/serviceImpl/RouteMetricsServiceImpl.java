package com.routemin.RouteMinBackend.serviceImpl;

import com.routemin.RouteMinBackend.service.RouteMetricsService;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class RouteMetricsServiceImpl implements RouteMetricsService {

    private static final double EARTH_RADIUS = 6371.0;

    private static final BigDecimal AVG_SPEED = BigDecimal.valueOf(50);

    @Override
    public BigDecimal calculateDistanceKm(
            BigDecimal lat1,
            BigDecimal lon1,
            BigDecimal lat2,
            BigDecimal lon2) {

        double latitude1 = Math.toRadians(lat1.doubleValue());
        double longitude1 = Math.toRadians(lon1.doubleValue());

        double latitude2 = Math.toRadians(lat2.doubleValue());
        double longitude2 = Math.toRadians(lon2.doubleValue());

        double deltaLat = latitude2 - latitude1;
        double deltaLon = longitude2 - longitude1;

        double a =
                Math.sin(deltaLat / 2) * Math.sin(deltaLat / 2)
                        + Math.cos(latitude1)
                        * Math.cos(latitude2)
                        * Math.sin(deltaLon / 2)
                        * Math.sin(deltaLon / 2);

        double c = 2 * Math.atan2(
                Math.sqrt(a),
                Math.sqrt(1 - a));

        double distance = EARTH_RADIUS * c;

        return BigDecimal.valueOf(distance)
                .setScale(2, RoundingMode.HALF_UP);
    }

    @Override
    public BigDecimal calculateEstimatedTimeHours(BigDecimal distanceKm) {
        return distanceKm.divide(
                AVG_SPEED,
                2,
                RoundingMode.HALF_UP);
    }
}
