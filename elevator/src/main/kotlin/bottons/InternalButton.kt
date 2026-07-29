package org.elevator.bottons

import org.elevator.enums.ElevatorDirection
import org.elevator.model.ElevatorController

class InternalButton(
    val elevatorController: ElevatorController
) {
    fun pressButton(floorNumber:Int){
        elevatorController.submitRequest(floorNumber);
    }
}