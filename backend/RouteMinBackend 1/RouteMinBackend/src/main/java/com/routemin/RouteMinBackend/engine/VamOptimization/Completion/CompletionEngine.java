package com.routemin.RouteMinBackend.engine.VamOptimization.Completion;

import com.routemin.RouteMinBackend.engine.model.WorkingTransportationProblem;

public interface CompletionEngine {

    CompletionResult complete(WorkingTransportationProblem problem);
}
