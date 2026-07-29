package org.elevator.entity

import org.elevator.enums.DoorState

class Door(
    var doorState: DoorState,
) {
    fun closeDoor(id: Int) {
        doorState = DoorState.DOOR_CLOSE
        System.out.println("Closing the Elevator door of elevator:" + id);
    }

    fun openDoor(id: Int) {
        doorState = DoorState.DOOR_OPEN
        System.out.println("Opening the Elevator door of elevator:" + id);
    }
}