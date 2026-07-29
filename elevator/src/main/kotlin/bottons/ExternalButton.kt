package org.elevator.bottons

import org.elevator.enums.ElevatorDirection

class ExternalButton(
    val externalDispatcher: ExternalDispatcher
){
    fun pressButton(floorNumber:Int, elevatorDirection: ElevatorDirection){
        externalDispatcher.submitExternalRequest(floorNumber, elevatorDirection);
    }
}
