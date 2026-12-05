package com.routemin.RouteMinBackend.engine.factory;

import com.routemin.RouteMinBackend.enums.AlgorithmType;
import com.routemin.RouteMinBackend.engine.strategy.OptimizationAlgorithm;

public interface AlgorithmFactory {

    OptimizationAlgorithm getAlgorithm(AlgorithmType algorithm);
}
