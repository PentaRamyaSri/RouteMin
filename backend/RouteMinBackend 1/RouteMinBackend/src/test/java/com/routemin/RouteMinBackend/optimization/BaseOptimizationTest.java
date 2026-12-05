package com.routemin.RouteMinBackend.optimization;

import com.routemin.RouteMinBackend.engine.algorithm.lcm.LeastCostAlgorithm;
import com.routemin.RouteMinBackend.engine.algorithm.nwcr.NorthWestCornerAlgorithm;
import com.routemin.RouteMinBackend.engine.algorithm.vam.VogelApproximationAlgorithm;
import com.routemin.RouteMinBackend.engine.builder.WorkingProblemBuilder;
import com.routemin.RouteMinBackend.engine.builder.WorkingProblemBuilderImpl;
import com.routemin.RouteMinBackend.engine.degeneracy.DegeneracyChecker;
import com.routemin.RouteMinBackend.engine.degeneracy.DegeneracyCheckerImpl;
import com.routemin.RouteMinBackend.engine.helper.AllocationHelperImpl;
import org.junit.jupiter.api.TestInstance;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(classes = {

        AllocationHelperImpl.class,
        WorkingProblemBuilderImpl.class,
        DegeneracyCheckerImpl.class,
        NorthWestCornerAlgorithm.class,
        LeastCostAlgorithm.class,
        VogelApproximationAlgorithm.class

})
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class BaseOptimizationTest {

    @Autowired
    protected NorthWestCornerAlgorithm northWestCornerAlgorithm;

    @Autowired
    protected LeastCostAlgorithm leastCostAlgorithm;

    @Autowired
    protected VogelApproximationAlgorithm vogelApproximationAlgorithm;

    @Autowired
    protected WorkingProblemBuilder workingProblemBuilder;

    @Autowired
    private DegeneracyChecker degeneracyChecker;
}
