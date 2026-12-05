package com.routemin.RouteMinBackend.engine.util;

import java.math.BigDecimal;

public final class OptimizationConstants {
    private OptimizationConstants() {
    }

    public static final BigDecimal INFINITE_COST = BigDecimal.valueOf(999999999);
    public static final Long DUMMY_ID = -1L;
}
