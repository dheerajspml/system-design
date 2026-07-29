package org.elevator.strategy

import org.elevator.enums.ElevatorDirection
import org.elevator.model.ElevatorController

interface ElevatorSelectionStrategy {
    fun selectElevator(requestFloor: Int, elevatorDirection: ElevatorDirection, controllers:List<ElevatorController> ) : ElevatorController

}