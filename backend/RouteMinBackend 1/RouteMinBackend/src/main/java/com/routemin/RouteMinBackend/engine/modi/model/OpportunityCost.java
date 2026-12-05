package com.routemin.RouteMinBackend.engine.modi.model;

import com.routemin.RouteMinBackend.engine.model.Cell;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OpportunityCost {

    private Cell cell;
    private BigDecimal value;
}
