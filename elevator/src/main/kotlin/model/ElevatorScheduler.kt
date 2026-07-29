package org.elevator.model

import org.elevator.enums.ElevatorDirection
import org.elevator.strategy.ElevatorSelectionStrategy

class ElevatorScheduler (
    private val elevatorController : List<ElevatorController>,
    val elevatorSelectionStrategy : ElevatorSelectionStrategy

) {
    fun assignElevator(floorNumber:Int, elevatorDirection: ElevatorDirection): ElevatorController{
        return  elevatorSelectionStrategy.selectElevator(floorNumber, elevatorDirection, elevatorController)
    }
}