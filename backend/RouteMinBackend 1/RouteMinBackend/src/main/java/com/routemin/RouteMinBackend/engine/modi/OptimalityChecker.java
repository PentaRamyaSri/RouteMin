package com.routemin.RouteMinBackend.engine.modi;

import com.routemin.RouteMinBackend.engine.modi.model.OpportunityCostMatrix;

public interface OptimalityChecker {

    boolean isOptimal(OpportunityCostMatrix opportunityCostMatrix);
}
