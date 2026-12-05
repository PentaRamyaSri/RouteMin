package com.routemin.RouteMinBackend.engine.modi;

import com.routemin.RouteMinBackend.engine.model.Allocation;
import com.routemin.RouteMinBackend.engine.model.InitialSolution;
import com.routemin.RouteMinBackend.engine.model.WorkingTransportationProblem;
import com.routemin.RouteMinBackend.engine.modi.model.PotentialResult;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class PotentialCalculatorImpl implements PotentialCalculator{

    @Override
    public PotentialResult calculate(
            InitialSolution solution,
            WorkingTransportationProblem problem) {

        BigDecimal[] u = new BigDecimal[problem.getFactoryCount()];
        BigDecimal[] v = new BigDecimal[problem.getWarehouseCount()];

        /*
         * MODI convention:
         * Start with U0 = 0.
         */
        u[0] = BigDecimal.ZERO;
        boolean updated;

        do {

            updated = false;

            for (Allocation allocation : solution.getAllocations()) {
                int row = allocation.getFactoryIndex();
                int column = allocation.getWarehouseIndex();
                BigDecimal cost = problem.getCost(row, column);

                /*
                 * U known -> calculate V
                 */
                if (u[row] != null && v[column] == null) {
                    v[column] = cost.subtract(u[row]);
                    updated = true;
                }

                /*
                 * V known -> calculate U
                 */
                else if (v[column] != null && u[row] == null) {
                    u[row] = cost.subtract(v[column]);
                    updated = true;
                }
            }

        } while (updated);

        System.out.println("U Potentials:");
        for (int i = 0; i < u.length; i++) {
            System.out.println("u[" + i + "] = " + u[i]);
        }

        System.out.println("V Potentials:");
        for (int j = 0; j < v.length; j++) {
            System.out.println("v[" + j + "] = " + v[j]);
        }
        return PotentialResult.builder()
                .uPotentials(u)
                .vPotentials(v)
                .build();
    }
}
