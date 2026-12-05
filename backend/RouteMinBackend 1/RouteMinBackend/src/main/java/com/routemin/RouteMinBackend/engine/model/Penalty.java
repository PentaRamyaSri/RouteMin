package com.routemin.RouteMinBackend.engine.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Penalty {

    private boolean rowPenalty;
    private int index;
    private BigDecimal value;
}
