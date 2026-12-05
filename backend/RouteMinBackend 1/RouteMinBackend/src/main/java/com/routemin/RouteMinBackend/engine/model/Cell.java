package com.routemin.RouteMinBackend.engine.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class Cell {

    private int row;
    private int column;

    public static Cell of(int row, int column) {
        return new Cell(row, column);
    }
}
