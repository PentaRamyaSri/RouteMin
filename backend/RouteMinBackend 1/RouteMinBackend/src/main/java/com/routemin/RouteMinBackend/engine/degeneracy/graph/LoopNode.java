package com.routemin.RouteMinBackend.engine.degeneracy.graph;

import com.routemin.RouteMinBackend.engine.model.Cell;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoopNode {

    private Cell cell;
    private LoopDirection direction;
}
