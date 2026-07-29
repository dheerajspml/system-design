package org.elevator.entity

import org.elevator.bottons.ExternalButton
import org.elevator.enums.ElevatorDirection

class Floor(
    val floorNumber: Int,
    val upButton: ExternalButton,
    val downButton: ExternalButton,
) {
    fun pressUpButton(){
       upButton.pressButton(floorNumber, ElevatorDirection.UP)
    }
    fun pressDownButton(){
       downButton.pressButton(floorNumber, ElevatorDirection.DOWN)
    }
}