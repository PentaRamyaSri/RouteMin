package com.routemin.RouteMinBackend.optimization.algorithm;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;

import com.routemin.RouteMinBackend.engine.model.InitialSolution;
import com.routemin.RouteMinBackend.engine.model.TransportationProblem;
import com.routemin.RouteMinBackend.engine.model.WorkingTransportationProblem;
import com.routemin.RouteMinBackend.optimization.BaseOptimizationTest;
import com.routemin.RouteMinBackend.optimization.data.TransportationProblemFactory;
import com.routemin.RouteMinBackend.optimization.util.SolutionPrinter;

public class LeastCostAlgorithmTest extends BaseOptimizationTest {

    @Test
    void shouldGenerateInitialSolution() {

//        TransportationProblem problem = TransportationProblemFactory.balancedProblem();
//        TransportationProblem problem = TransportationProblemFactory.dummyWarehouse();
//        TransportationProblem problem = TransportationProblemFactory.dummyFactoryProblem();
//        TransportationProblem problem = TransportationProblemFactory.unavailableRouteProblem();
        TransportationProblem problem = TransportationProblemFactory.equalCostProblem();
        WorkingTransportationProblem workingProblem = workingProblemBuilder.build(problem);
        InitialSolution solution = leastCostAlgorithm.solve(workingProblem);

        SolutionPrinter.print(
                "Least Cost Method",
                problem,
                solution);

        assertNotNull(solution);

    }

}
