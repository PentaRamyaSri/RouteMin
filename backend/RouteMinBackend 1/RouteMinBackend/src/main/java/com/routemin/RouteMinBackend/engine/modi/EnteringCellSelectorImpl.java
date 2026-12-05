package com.routemin.RouteMinBackend.engine.modi;

import com.routemin.RouteMinBackend.engine.modi.model.OpportunityCost;
import com.routemin.RouteMinBackend.engine.modi.model.OpportunityCostMatrix;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class EnteringCellSelectorImpl implements EnteringCellSelector{

    @Override
    public OpportunityCost select(OpportunityCostMatrix opportunityCostMatrix) {

        OpportunityCost enteringCell = null;
        for (OpportunityCost opportunityCost : opportunityCostMatrix.getOpportunityCosts()) {

            if (enteringCell == null || opportunityCost.getValue().compareTo(
                    enteringCell.getValue()) < 0) {
                enteringCell = opportunityCost;
            }
        }

        if (enteringCell == null) {
            throw new IllegalStateException("No opportunity costs available.");
        }

        return enteringCell;
    }
}
