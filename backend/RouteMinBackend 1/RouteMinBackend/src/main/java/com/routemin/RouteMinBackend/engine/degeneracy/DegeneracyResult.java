package com.routemin.RouteMinBackend.engine.degeneracy;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DegeneracyResult {

    private boolean degenerate;

    private int requiredAllocations;

    private int currentAllocations;

    private int missingAllocations;
}
