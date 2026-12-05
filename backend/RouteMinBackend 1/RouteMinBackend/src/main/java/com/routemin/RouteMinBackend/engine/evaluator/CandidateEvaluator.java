package com.routemin.RouteMinBackend.engine.evaluator;

import com.routemin.RouteMinBackend.engine.model.Cell;
import com.routemin.RouteMinBackend.engine.model.WorkingTransportationProblem;

import java.util.List;

public interface CandidateEvaluator {

    Cell selectBestCandidate(
            WorkingTransportationProblem problem,
            List<Cell> candidates
    );
}
