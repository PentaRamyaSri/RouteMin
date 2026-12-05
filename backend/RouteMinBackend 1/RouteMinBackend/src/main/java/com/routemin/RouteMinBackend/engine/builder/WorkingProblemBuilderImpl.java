package com.routemin.RouteMinBackend.engine.builder;

import com.routemin.RouteMinBackend.engine.model.ActiveMatrix;
import com.routemin.RouteMinBackend.engine.model.TransportationProblem;
import com.routemin.RouteMinBackend.engine.model.WorkingTransportationProblem;
import com.routemin.RouteMinBackend.engine.util.MatrixCopyUtil;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class WorkingProblemBuilderImpl implements WorkingProblemBuilder{

    @Override
    public WorkingTransportationProblem build(TransportationProblem problem) {
        return WorkingTransportationProblem.builder()
                .problem(problem)
                .supply(MatrixCopyUtil.copy(problem.getSupply()))
                .demand(MatrixCopyUtil.copy(problem.getDemand()))
                .costMatrix(MatrixCopyUtil.copy(problem.getCostMatrix()))
                .activeMatrix(buildActiveMatrix(problem))
                .build();
    }

    private ActiveMatrix buildActiveMatrix(TransportationProblem problem){

        boolean[] rows = new boolean[problem.getFactoryCount()];
        boolean[] columns = new boolean[problem.getWarehouseCount()];

        Arrays.fill(rows,true);
        Arrays.fill(columns,true);

        return ActiveMatrix.builder()
                .activeRows(rows)
                .activeColumns(columns)
                .build();
    }

}
