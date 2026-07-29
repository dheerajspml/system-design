package org.elevator.bottons

import org.elevator.enums.ElevatorDirection
import org.elevator.model.ElevatorScheduler

class ExternalDispatcher(
    val elevatorScheduler: ElevatorScheduler,
) {
    fun submitExternalRequest(floorNumber:Int, elevatorDirection: ElevatorDirection){
       val elevatorController = elevatorScheduler.assignElevator(floorNumber, elevatorDirection);
        elevatorController.submitRequest(floorNumber);
    }
}