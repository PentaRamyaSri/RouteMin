package com.routemin.RouteMinBackend.engine.modi;

import com.routemin.RouteMinBackend.engine.degeneracy.graph.LoopDetector;
import com.routemin.RouteMinBackend.engine.model.Allocation;
import com.routemin.RouteMinBackend.engine.model.Cell;
import com.routemin.RouteMinBackend.engine.model.InitialSolution;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;


@Service
@RequiredArgsConstructor
public class AllocationAdjusterImpl implements AllocationAdjuster{

    private final LoopDetector loopDetector;

    @Override
    public InitialSolution adjust(InitialSolution solution, Cell enteringCell) {

        List<Cell> loop = loopDetector.findLoop(solution, enteringCell)
                .orElseThrow(() -> new IllegalStateException("Unable to find adjustment loop."));

        List<Allocation> allocations = copyAllocations(solution.getAllocations());

        BigDecimal theta = findTheta(allocations, loop);

        Allocation leavingAllocation =
                findLeavingAllocation(
                        allocations,
                        loop,
                        theta);

        applyAdjustments(
                allocations,
                loop,
                theta);

        allocations.remove(leavingAllocation);

        return InitialSolution.builder()
                .allocations(allocations)
                .build();
    }

    private List<Allocation> copyAllocations(List<Allocation> allocations) {

        List<Allocation> copy = new ArrayList<>();
        for (Allocation allocation : allocations) {

            copy.add(
                    Allocation.builder()
                            .factoryIndex(allocation.getFactoryIndex())
                            .warehouseIndex(allocation.getWarehouseIndex())
                            .quantity(allocation.getQuantity())
                            .build());
        }

        return copy;
    }

    private BigDecimal findTheta(
            List<Allocation> allocations,
            List<Cell> loop) {

        BigDecimal theta = null;

        for (int i = 1; i < loop.size(); i += 2) {

            Allocation allocation =
                    findAllocation(
                            allocations,
                            loop.get(i));

            if (allocation == null) {
                throw new IllegalStateException(
                        "Allocation not found for cell : "
                                + loop.get(i));
            }

            if (theta == null
                    || allocation.getQuantity().compareTo(theta) < 0) {

                theta = allocation.getQuantity();
            }
        }

        return theta;
    }

    private void applyAdjustments(
            List<Allocation> allocations,
            List<Cell> loop,
            BigDecimal theta) {

        for (int i = 0; i < loop.size(); i++) {

            Cell cell = loop.get(i);

            Allocation allocation =
                    findAllocation(
                            allocations,
                            cell);

            /*
             * Even positions (+)
             */
            if (i % 2 == 0) {

                if (allocation == null) {

                    allocations.add(
                            Allocation.builder()
                                    .factoryIndex(cell.getRow())
                                    .warehouseIndex(cell.getColumn())
                                    .quantity(theta)
                                    .build());
                } else {

                    allocation.setQuantity(
                            allocation.getQuantity()
                                    .add(theta));
                }
            }

            /*
             * Odd positions (-)
             */
            else {

                if (allocation == null) {
                    throw new IllegalStateException(
                            "Minus allocation missing.");
                }

                allocation.setQuantity(
                        allocation.getQuantity()
                                .subtract(theta));
            }
        }
    }

    private Allocation findAllocation(
            List<Allocation> allocations,
            Cell cell) {

        for (Allocation allocation : allocations) {

            if (allocation.getFactoryIndex() == cell.getRow()
                    && allocation.getWarehouseIndex() == cell.getColumn()) {

                return allocation;
            }
        }

        return null;
    }

    private Allocation findLeavingAllocation(
            List<Allocation> allocations,
            List<Cell> loop,
            BigDecimal theta) {

        for (int i = 1; i < loop.size(); i += 2) {

            Allocation allocation =
                    findAllocation(
                            allocations,
                            loop.get(i));

            if (allocation != null
                    && allocation.getQuantity().compareTo(theta) == 0) {

                return allocation;
            }
        }

        throw new IllegalStateException(
                "Unable to determine leaving allocation.");
    }
}
