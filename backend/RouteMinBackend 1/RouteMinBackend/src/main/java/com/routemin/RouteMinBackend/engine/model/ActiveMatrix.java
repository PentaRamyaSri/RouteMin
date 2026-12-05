package com.routemin.RouteMinBackend.engine.model;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ActiveMatrix {

    private boolean[] activeRows;
    private boolean[] activeColumns;
    public boolean isRowActive(int row){
        return activeRows[row];
    }

    public boolean isColumnActive(int column){
        return activeColumns[column];
    }

    public void deactivateRow(int row){
        activeRows[row] = false;
    }

    public void deactivateColumn(int column){
        activeColumns[column] = false;
    }

    public ActiveMatrix copy() {
        return ActiveMatrix.builder()
                .activeRows(activeRows.clone())
                .activeColumns(activeColumns.clone())
                .build();
    }

    public int getFactoryCount() {
        return activeRows.length;
    }

    public int getWarehouseCount() {
        return activeColumns.length;
    }
}
