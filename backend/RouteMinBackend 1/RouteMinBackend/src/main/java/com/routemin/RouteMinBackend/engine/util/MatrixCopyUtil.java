package com.routemin.RouteMinBackend.engine.util;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public final class MatrixCopyUtil {

    private MatrixCopyUtil() {
        // Prevent instantiation
    }


    // Creates a copy of a BigDecimal array.
    public static BigDecimal[] copy(BigDecimal[] source) {

        BigDecimal[] target = new BigDecimal[source.length];
        System.arraycopy(source, 0, target, 0, source.length);
        return target;
    }


    // Creates a deep copy of a BigDecimal matrix.
    public static BigDecimal[][] copy(BigDecimal[][] source) {

        BigDecimal[][] target = new BigDecimal[source.length][];
        for (int i = 0; i < source.length; i++) {
            target[i] = source[i].clone();
        }

        return target;
    }


    // Creates a deep copy of a boolean matrix.
    public static boolean[][] copy(boolean[][] source) {

        boolean[][] target = new boolean[source.length][];
        for (int i = 0; i < source.length; i++) {
            target[i] = source[i].clone();
        }

        return target;
    }

    // Creates a copy of a List<Long>.
    public static List<Long> copyIds(List<Long> source) {
        return new ArrayList<>(source);
    }

    // Creates a copy of a List<Boolean>.
    public static List<Boolean> copyFlags(List<Boolean> source) {
        return new ArrayList<>(source);
    }

}

