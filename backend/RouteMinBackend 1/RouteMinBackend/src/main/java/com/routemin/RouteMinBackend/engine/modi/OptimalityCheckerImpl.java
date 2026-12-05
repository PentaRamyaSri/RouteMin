package com.routemin.RouteMinBackend.engine.modi;

import com.routemin.RouteMinBackend.engine.modi.model.OpportunityCost;
import com.routemin.RouteMinBackend.engine.modi.model.OpportunityCostMatrix;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class OptimalityCheckerImpl implements OptimalityChecker{

    @Override
    public boolean isOptimal(OpportunityCostMatrix opportunityCostMatrix) {

        for (OpportunityCost cost : opportunityCostMatrix.getOpportunityCosts()) {
            if (cost.getValue().compareTo(BigDecimal.ZERO) < 0) {
                return false;
            }
        }

        return true;
    }

}
