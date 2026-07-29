package org.elevator.model

import org.elevator.entity.Door
import org.elevator.enums.DoorState
import org.elevator.enums.ElevatorDirection

class ElevatorCar(
    val id: Int,
    var currentFloor: Int =0,
    var nextFloorStoppage: Int =0,
    var movingDirection: ElevatorDirection = ElevatorDirection.IDLE,
    val door: Door = Door(
        doorState = DoorState.DOOR_CLOSE
    ),
) {


    fun showDisplay() {
        println("elevator:" + id + " Current floor: " + currentFloor + " going: " + movingDirection)
    }

    fun moveElevator(destinationFloor: Int) {
        nextFloorStoppage = destinationFloor
        if (currentFloor == nextFloorStoppage) {
            door.openDoor(id)
            return
        }
        val startFloor = currentFloor
        door.closeDoor(id)
        if (nextFloorStoppage >= currentFloor) {
            movingDirection = ElevatorDirection.UP
            showDisplay()
            for (floorNumber in startFloor..(nextFloorStoppage)) {
                try {
                    Thread.sleep(5)
                } catch (e: Exception) {

                }
                showDisplay()
                currentFloor = floorNumber;
            }
        } else {
            movingDirection = ElevatorDirection.DOWN
            showDisplay()
            for (floorNumber in nextFloorStoppage downTo currentFloor - 1) {
                try {
                    Thread.sleep(5)
                } catch (e: Exception) {

                }
                showDisplay()
            }
        }
        door.openDoor(id)
    }
}