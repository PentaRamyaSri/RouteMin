package com.routemin.RouteMinBackend.engine.modi;

import com.routemin.RouteMinBackend.engine.modi.model.OpportunityCost;
import com.routemin.RouteMinBackend.engine.modi.model.OpportunityCostMatrix;

public interface EnteringCellSelector {

    OpportunityCost select(OpportunityCostMatrix opportunityCostMatrix);
}
