package com.routemin.RouteMinBackend.engine.util;

import java.math.BigDecimal;

public final class MatrixExpansionUtil {

    private MatrixExpansionUtil() {
    }


    // Adds one extra element at the end.
    public static BigDecimal[] expandBigDecimalArray(BigDecimal[] source, BigDecimal newValue) {

        BigDecimal[] expanded = new BigDecimal[source.length + 1];
        System.arraycopy(source, 0, expanded, 0, source.length);
        expanded[source.length] = newValue;
        return expanded;
    }


    // Adds one extra column.
    public static BigDecimal[][] expandWithColumn(BigDecimal[][] source, BigDecimal defaultValue) {

        int rows = source.length;
        int columns = source[0].length;
        BigDecimal[][] expanded = new BigDecimal[rows][columns + 1];

        for (int i = 0; i < rows; i++) {
            System.arraycopy(source[i], 0, expanded[i], 0, columns);
            expanded[i][columns] = defaultValue;
        }
        return expanded;
    }


    // Adds one extra row.
    public static BigDecimal[][] expandWithRow(BigDecimal[][] source, BigDecimal defaultValue) {
        int rows = source.length;
        int columns = source[0].length;
        BigDecimal[][] expanded = new BigDecimal[rows + 1][columns];
        for (int i = 0; i < rows; i++) {
            System.arraycopy(source[i], 0, expanded[i], 0, columns);
        }

        for (int j = 0; j < columns; j++) {
            expanded[rows][j] = defaultValue;
        }
        return expanded;
    }


    //Adds one extra column to boolean matrix.
    public static boolean[][] expandWithColumn(boolean[][] source) {

        int rows = source.length;
        int columns = source[0].length;
        boolean[][] expanded = new boolean[rows][columns + 1];
        for (int i = 0; i < rows; i++) {
            System.arraycopy(source[i], 0, expanded[i], 0, columns);
        }
        return expanded;
    }

    // Adds one extra row to boolean matrix.
    public static boolean[][] expandWithRow(boolean[][] source) {

        int rows = source.length;
        int columns = source[0].length;
        boolean[][] expanded = new boolean[rows + 1][columns];
        for (int i = 0; i < rows; i++) {
            System.arraycopy(source[i], 0, expanded[i], 0, columns);
        }

        return expanded;
    }
}

