package com.routemin.RouteMinBackend.engine.model;

import com.routemin.RouteMinBackend.engine.util.OptimizationConstants;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class  WorkingTransportationProblem {

     // Original immutable problem
    private TransportationProblem problem;

     // Mutable working data
    private BigDecimal[] supply;

    private BigDecimal[] demand;

    private BigDecimal[][] costMatrix;

    private boolean[] activeRows;

    private boolean[] activeColumns;

    public BigDecimal[] getRemainingSupply() {
        return supply.clone();
    }

    public BigDecimal[] getRemainingDemand() {
        return demand.clone();
    }

    public boolean[] getActiveRows() {
        return activeMatrix.getActiveRows().clone();
    }

    public boolean[] getActiveColumns() {
        return activeMatrix.getActiveColumns().clone();
    }



    // Active rows/columns
    private ActiveMatrix activeMatrix;

    public boolean isDummyFactory(int row) {
        return isDummyId(problem.getFactoryIds().get(row));
    }

    public boolean isDummyWarehouse(int column) {
        return isDummyId(problem.getWarehouseIds().get(column));
    }

    private boolean isDummyId(Long id) {
        return OptimizationConstants.DUMMY_ID.equals(id);
    }


    public BigDecimal getSupply(int row) {
        return supply[row];
    }

    public BigDecimal getDemand(int column) {
        return demand[column];
    }

    public BigDecimal getCost(int row, int column) {
        return costMatrix[row][column];
    }

    public int getFactoryCount() {
        return supply.length;
    }

    public int getWarehouseCount() {
        return demand.length;
    }

    public boolean isFactoryExhausted(int row){
        return supply[row].compareTo(BigDecimal.ZERO) == 0;

    }

    public boolean isWarehouseExhausted(int column){
        return demand[column].compareTo(BigDecimal.ZERO) == 0;

    }

    public void allocateQuantity(
            int row,
            int column,
            BigDecimal quantity) {

        supply[row] = getSupply(row).subtract(quantity);
        demand[column] = getDemand(column).subtract(quantity);
    }

    public boolean isRowActive(int row){
        return activeMatrix.isRowActive(row);
    }

    public boolean isColumnActive(int column){
        return activeMatrix.isColumnActive(column);
    }

    public void deactivateRow(int row){
        activeMatrix.deactivateRow(row);
    }

    public void deactivateColumn(int column){
        activeMatrix.deactivateColumn(column);
    }
    public int getRequiredAllocations() {
        return getFactoryCount()
                + getWarehouseCount()
                - 1;
    }

    public WorkingTransportationProblem copy() {

        return WorkingTransportationProblem.builder()
                .problem(problem)
                .supply(supply.clone())
                .demand(demand.clone())
                .costMatrix(copyMatrix(costMatrix))
                .activeMatrix(activeMatrix.copy())
                .build();
    }

    private BigDecimal[][] copyMatrix(BigDecimal[][] matrix) {

        BigDecimal[][] copy = new BigDecimal[matrix.length][];

        for (int i = 0; i < matrix.length; i++) {
            copy[i] = matrix[i].clone();
        }

        return copy;
    }




}
