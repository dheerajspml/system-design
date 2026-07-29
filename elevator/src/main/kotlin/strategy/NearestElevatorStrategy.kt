package org.elevator.strategy

import org.elevator.enums.ElevatorDirection
import org.elevator.model.ElevatorController


class NearestElevatorStrategy : ElevatorSelectionStrategy {
    override fun selectElevator(
        requestFloor: Int,
        elevatorDirection: ElevatorDirection,
        controllers: List<ElevatorController>
    ): ElevatorController {
        var bestElevator: ElevatorController? = null
        var minDist = Integer.MAX_VALUE;
        for (controller in controllers) {
            val nextFloorStoppage = controller.elevatorCar.nextFloorStoppage
            val isSameDirectionCandidate =
                (controller.elevatorCar.movingDirection == elevatorDirection ) &&
                        (elevatorDirection== ElevatorDirection.UP && nextFloorStoppage <= requestFloor) ||
                        (elevatorDirection == ElevatorDirection.DOWN && nextFloorStoppage >= requestFloor)
            var dist = Math.abs(nextFloorStoppage - requestFloor);
            if (isSameDirectionCandidate && dist < minDist) {
                minDist = dist;
                bestElevator= controller;
            }
        }

        if (bestElevator == null) {
            for (controller in controllers) {
                if (controller.elevatorCar.movingDirection == ElevatorDirection.IDLE) {
                    bestElevator= controller
                    break
                }
            }

            if (bestElevator == null) {
                bestElevator= controllers.get(0)
            }
        }
        return bestElevator
    }
}