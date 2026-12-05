package com.routemin.RouteMinBackend.engine.builder;

import com.routemin.RouteMinBackend.engine.model.TransportationProblem;
import com.routemin.RouteMinBackend.engine.model.WorkingTransportationProblem;

public interface WorkingProblemBuilder {

    WorkingTransportationProblem build(TransportationProblem problem);
}
