package com.routemin.RouteMinBackend.engine.factory;

import com.routemin.RouteMinBackend.enums.AlgorithmType;
import com.routemin.RouteMinBackend.engine.algorithm.lcm.LeastCostAlgorithm;
import com.routemin.RouteMinBackend.engine.algorithm.nwcr.NorthWestCornerAlgorithm;
import com.routemin.RouteMinBackend.engine.algorithm.vam.VogelApproximationAlgorithm;
import com.routemin.RouteMinBackend.engine.strategy.OptimizationAlgorithm;
import com.routemin.RouteMinBackend.exception.BadRequestException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AlgorithmFactoryImpl implements AlgorithmFactory{

    private final NorthWestCornerAlgorithm northWestCornerAlgorithm;

    private final LeastCostAlgorithm leastCostAlgorithm;

    private final VogelApproximationAlgorithm vogelApproximationAlgorithm;

    @Override
    public OptimizationAlgorithm getAlgorithm(AlgorithmType algorithm) {
        return switch (algorithm) {

            case NWCR -> northWestCornerAlgorithm;

            case LCM -> leastCostAlgorithm;

            case VAM -> vogelApproximationAlgorithm;

            default -> throw new BadRequestException(
                    "Unsupported Algorithm : " + algorithm);
        };
    }
}
