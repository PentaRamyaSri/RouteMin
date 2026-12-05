package com.routemin.RouteMinBackend.optimization.comparison;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import com.routemin.RouteMinBackend.engine.degeneracy.DegeneracyChecker;
import com.routemin.RouteMinBackend.engine.degeneracy.DegeneracyResult;
import com.routemin.RouteMinBackend.engine.model.InitialSolution;
import com.routemin.RouteMinBackend.engine.model.TransportationProblem;
import com.routemin.RouteMinBackend.engine.model.WorkingTransportationProblem;
import com.routemin.RouteMinBackend.optimization.BaseOptimizationTest;
import com.routemin.RouteMinBackend.optimization.data.TransportationProblemFactory;
import com.routemin.RouteMinBackend.optimization.util.SolutionPrinter;

public class AlgorithmComparisonTest extends BaseOptimizationTest {

	@Autowired
	private DegeneracyChecker degeneracyChecker;

	@Test
	void compareBalancedProblem() {
		executeComparison(TransportationProblemFactory.balancedProblem());
	}

	@Test
	void compareDummyWarehouseProblem() {
		executeComparison(TransportationProblemFactory.dummyWarehouse());
	}

	@Test
	void compareLargeTransportationProblem() {
		executeComparison(TransportationProblemFactory.largeProblem());
	}

	@Test
	void compareRestrictedRouteProblem() {

		TransportationProblem problem = TransportationProblemFactory.unavailableRouteProblem();

		runLeastCost(problem);

		runVogel(problem);
	}

	private void executeComparison(TransportationProblem problem) {

		runNorthWestCorner(problem);

		runLeastCost(problem);

		runVogel(problem);
	}

	private void runNorthWestCorner(TransportationProblem problem) {

		WorkingTransportationProblem workingProblem = workingProblemBuilder.build(problem);

		InitialSolution solution = northWestCornerAlgorithm.solve(workingProblem);

		SolutionPrinter.print("North West Corner Rule", problem, solution);

		printDegeneracy(solution, workingProblem);
	}

	private void runLeastCost(TransportationProblem problem) {

		WorkingTransportationProblem workingProblem = workingProblemBuilder.build(problem);

		InitialSolution solution = leastCostAlgorithm.solve(workingProblem);

		SolutionPrinter.print("Least Cost Method", problem, solution);

		printDegeneracy(solution, workingProblem);
	}

	private void runVogel(TransportationProblem problem) {

		WorkingTransportationProblem workingProblem = workingProblemBuilder.build(problem);

		InitialSolution solution = vogelApproximationAlgorithm.solve(workingProblem);

		SolutionPrinter.print("Vogel Approximation Method", problem, solution);

		printDegeneracy(solution, workingProblem);
	}

	private void printDegeneracy(InitialSolution solution, WorkingTransportationProblem problem) {

		DegeneracyResult result = degeneracyChecker.check(solution, problem);

		System.out.println();
		System.out.println("Degeneracy Check");
		System.out.println("-------------------------");
		System.out.println("Required Allocations : " + result.getRequiredAllocations());

		System.out.println("Current Allocations : " + result.getCurrentAllocations());

		System.out.println("Missing Allocations : " + result.getMissingAllocations());

		System.out.println("Degenerate : " + result.isDegenerate());

		System.out.println();
	}

}
