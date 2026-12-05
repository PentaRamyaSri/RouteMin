package com.routemin.RouteMinBackend.optimization.data;

import java.math.BigDecimal;
import java.util.List;

import com.routemin.RouteMinBackend.engine.model.TransportationProblem;
import com.routemin.RouteMinBackend.engine.util.OptimizationConstants;

public final class TransportationProblemFactory {

    private TransportationProblemFactory(){}

    // -----------------------------
    // Balanced Problems
    // -----------------------------

    public static TransportationProblem balancedProblem(){
        return TransportationProblem.builder()
                .factoryIds(List.of(101L, 102L, 103L))
                .warehouseIds(List.of(201L, 202L, 203L))
                .supply(new BigDecimal[]{
                        BigDecimal.valueOf(20),
                        BigDecimal.valueOf(30),
                        BigDecimal.valueOf(25)
                })

                .demand(new BigDecimal[]{
                        BigDecimal.valueOf(10),
                        BigDecimal.valueOf(35),
                        BigDecimal.valueOf(30)
                })

                .costMatrix(new BigDecimal[][]{

                        {
                                BigDecimal.valueOf(8),
                                BigDecimal.valueOf(6),
                                BigDecimal.valueOf(10)
                        },

                        {
                                BigDecimal.valueOf(9),
                                BigDecimal.valueOf(12),
                                BigDecimal.valueOf(13)
                        },

                        {
                                BigDecimal.valueOf(14),
                                BigDecimal.valueOf(9),
                                BigDecimal.valueOf(16)
                        }

                })

                .restrictedRoutes(new boolean[][]{

                        {false, false, false},
                        {false, false, false},
                        {false, false, false}

                })

                .build();
    }

    public static TransportationProblem dummyWarehouse(){
        return TransportationProblem.builder()

                .factoryIds(List.of(
                        101L,
                        102L,
                        103L))

                .warehouseIds(List.of(
                        201L,
                        202L,
                        203L))

                .supply(new BigDecimal[]{
                        BigDecimal.valueOf(30),
                        BigDecimal.valueOf(40),
                        BigDecimal.valueOf(20)
                })

                .demand(new BigDecimal[]{
                        BigDecimal.valueOf(20),
                        BigDecimal.valueOf(30),
                        BigDecimal.valueOf(10)
                })

                .costMatrix(new BigDecimal[][]{

                        {
                                BigDecimal.valueOf(8),
                                BigDecimal.valueOf(6),
                                BigDecimal.valueOf(10)
                        },

                        {
                                BigDecimal.valueOf(9),
                                BigDecimal.valueOf(7),
                                BigDecimal.valueOf(4)
                        },

                        {
                                BigDecimal.valueOf(3),
                                BigDecimal.valueOf(4),
                                BigDecimal.valueOf(2)
                        }

                })

                .restrictedRoutes(new boolean[][]{

                        {false,false,false},
                        {false,false,false},
                        {false,false,false}

                })

                .build();
    }

    public static TransportationProblem dummyFactoryProblem() {

        return TransportationProblem.builder()

                .factoryIds(List.of(
                        101L,
                        102L,
                        103L))

                .warehouseIds(List.of(
                        201L,
                        202L,
                        203L))

                .supply(new BigDecimal[]{
                        BigDecimal.valueOf(15),
                        BigDecimal.valueOf(20),
                        BigDecimal.valueOf(25)
                })

                .demand(new BigDecimal[]{
                        BigDecimal.valueOf(20),
                        BigDecimal.valueOf(25),
                        BigDecimal.valueOf(30)
                })

                .costMatrix(new BigDecimal[][]{

                        {
                                BigDecimal.valueOf(8),
                                BigDecimal.valueOf(6),
                                BigDecimal.valueOf(10)
                        },

                        {
                                BigDecimal.valueOf(9),
                                BigDecimal.valueOf(7),
                                BigDecimal.valueOf(4)
                        },

                        {
                                BigDecimal.valueOf(3),
                                BigDecimal.valueOf(4),
                                BigDecimal.valueOf(2)
                        }

                })

                .restrictedRoutes(new boolean[][]{

                        {false,false,false},
                        {false,false,false},
                        {false,false,false}

                })

                .build();
    }
    public static TransportationProblem unavailableRouteProblem() {

        return TransportationProblem.builder()
                .factoryIds(List.of(
                        101L,
                        102L,
                        103L))
                .warehouseIds(List.of(
                        201L,
                        202L,
                        203L))
                .supply(new BigDecimal[]{
                        BigDecimal.valueOf(20),
                        BigDecimal.valueOf(30),
                        BigDecimal.valueOf(25)
                })

                .demand(new BigDecimal[]{
                        BigDecimal.valueOf(10),
                        BigDecimal.valueOf(35),
                        BigDecimal.valueOf(30)
                })

                .costMatrix(new BigDecimal[][]{
                        {
                                BigDecimal.valueOf(8),
                                OptimizationConstants.INFINITE_COST,
                                BigDecimal.valueOf(10)
                        },

                        {
                                BigDecimal.valueOf(9),
                                BigDecimal.valueOf(7),
                                BigDecimal.valueOf(4)
                        },

                        {
                                BigDecimal.valueOf(3),
                                BigDecimal.valueOf(4),
                                OptimizationConstants.INFINITE_COST
                        }

                })

                .restrictedRoutes(new boolean[][]{

                        {false,false,false},
                        {false,false,false},
                        {false,false,false}

                })

                .build();
    }
    public static TransportationProblem equalCostProblem() {

        return TransportationProblem.builder()

                .factoryIds(List.of(
                        101L,
                        102L,
                        103L))

                .warehouseIds(List.of(
                        201L,
                        202L,
                        203L))

                .supply(new BigDecimal[]{
                        BigDecimal.valueOf(20),
                        BigDecimal.valueOf(30),
                        BigDecimal.valueOf(25)
                })

                .demand(new BigDecimal[]{
                        BigDecimal.valueOf(10),
                        BigDecimal.valueOf(35),
                        BigDecimal.valueOf(30)
                })

                .costMatrix(new BigDecimal[][]{

                        {
                                BigDecimal.valueOf(5),
                                BigDecimal.valueOf(5),
                                BigDecimal.valueOf(5)
                        },

                        {
                                BigDecimal.valueOf(5),
                                BigDecimal.valueOf(5),
                                BigDecimal.valueOf(5)
                        },

                        {
                                BigDecimal.valueOf(5),
                                BigDecimal.valueOf(5),
                                BigDecimal.valueOf(5)
                        }

                })

                .restrictedRoutes(new boolean[][]{

                        {false,false,false},
                        {false,false,false},
                        {false,false,false}

                })

                .build();
    }

    public static TransportationProblem largeProblem() {

        return TransportationProblem.builder()

                .factoryIds(List.of(
                        101L,102L,103L,104L,105L))

                .warehouseIds(List.of(
                        201L,202L,203L,204L,205L))

                .supply(new BigDecimal[]{
                        BigDecimal.valueOf(25),
                        BigDecimal.valueOf(35),
                        BigDecimal.valueOf(20),
                        BigDecimal.valueOf(30),
                        BigDecimal.valueOf(40)
                })

                .demand(new BigDecimal[]{
                        BigDecimal.valueOf(20),
                        BigDecimal.valueOf(25),
                        BigDecimal.valueOf(30),
                        BigDecimal.valueOf(35),
                        BigDecimal.valueOf(40)
                })

                .costMatrix(new BigDecimal[][]{

                        {
                                BigDecimal.valueOf(8),
                                BigDecimal.valueOf(6),
                                BigDecimal.valueOf(9),
                                BigDecimal.valueOf(5),
                                BigDecimal.valueOf(7)
                        },

                        {
                                BigDecimal.valueOf(3),
                                BigDecimal.valueOf(4),
                                BigDecimal.valueOf(2),
                                BigDecimal.valueOf(6),
                                BigDecimal.valueOf(8)
                        },

                        {
                                BigDecimal.valueOf(9),
                                BigDecimal.valueOf(7),
                                BigDecimal.valueOf(5),
                                BigDecimal.valueOf(3),
                                BigDecimal.valueOf(4)
                        },

                        {
                                BigDecimal.valueOf(6),
                                BigDecimal.valueOf(8),
                                BigDecimal.valueOf(7),
                                BigDecimal.valueOf(4),
                                BigDecimal.valueOf(5)
                        },

                        {
                                BigDecimal.valueOf(5),
                                BigDecimal.valueOf(2),
                                BigDecimal.valueOf(6),
                                BigDecimal.valueOf(8),
                                BigDecimal.valueOf(3)
                        }

                })

                .restrictedRoutes(new boolean[][]{

                        {false,false,false,false,false},
                        {false,false,false,false,false},
                        {false,false,false,false,false},
                        {false,false,false,false,false},
                        {false,false,false,false,false}

                })

                .build();
    }
    /*
    public static TransportationProblem balanced3x3(){}

    public static TransportationProblem balanced4x4(){}

    // -----------------------------
    // Unbalanced Problems
    // -----------------------------

    public static TransportationProblem dummyWarehouse(){}

    public static TransportationProblem dummyFactory(){}

    // -----------------------------
    // Special Cases
    // -----------------------------

    public static TransportationProblem restrictedRoute(){}

    public static TransportationProblem equalCost(){}

    public static TransportationProblem largeProblem(){}

     */

}
