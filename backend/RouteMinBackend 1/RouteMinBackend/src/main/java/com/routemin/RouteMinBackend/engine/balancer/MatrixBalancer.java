package com.routemin.RouteMinBackend.engine.balancer;

import com.routemin.RouteMinBackend.engine.model.TransportationProblem;

public interface MatrixBalancer {

    TransportationProblem balance(TransportationProblem problem);
}
