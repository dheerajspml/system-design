package org.elevator.strategy

import org.elevator.enums.ElevatorDirection
import org.elevator.model.ElevatorController

class LeastBusyStrategy: ElevatorSelectionStrategy {
    override fun selectElevator(
        requestFloor: Int,
        elevatorDirection: ElevatorDirection,
        controllers: List<ElevatorController>
    ): ElevatorController {
        var bestElevator: ElevatorController? = null
        var minLoad = Int.MAX_VALUE
        for (controller in controllers) {
            val load: Int = controller.upMinPQ.size +
                    controller.downMaxPQ.size
            if (load < minLoad) {
                minLoad = load;
                bestElevator= controller;
            }
        }
        return bestElevator!!
    }
}