package com.routemin.RouteMinBackend.engine.modi.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PotentialResult {

    private BigDecimal[] uPotentials;
    private BigDecimal[] vPotentials;
}
