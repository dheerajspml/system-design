package org.elevator

import org.elevator.bottons.ExternalButton
import org.elevator.bottons.ExternalDispatcher
import org.elevator.bottons.InternalButton
import org.elevator.entity.Building
import org.elevator.entity.Floor
import org.elevator.model.ElevatorCar
import org.elevator.model.ElevatorController
import org.elevator.model.ElevatorScheduler
import org.elevator.strategy.NearestElevatorStrategy
import java.util.*

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val car1 : ElevatorCar = ElevatorCar(1)
    val controller1 : ElevatorController = ElevatorController(car1)
    val car2 : ElevatorCar = ElevatorCar(2)
    val controller2 : ElevatorController = ElevatorController(car2)
    val car3 : ElevatorCar = ElevatorCar(3)
    val controller3 : ElevatorController = ElevatorController(car3)
    val internalButton_for_elevator1 : InternalButton = InternalButton(controller1)
    val internalButton_for_elevator2 : InternalButton = InternalButton(controller2)
    val elevatorScheduler = ElevatorScheduler(Arrays.asList(controller1, controller2, controller3)
    , NearestElevatorStrategy())
    val externalDispatcher : ExternalDispatcher = ExternalDispatcher(elevatorScheduler)
    val externalButton : ExternalButton = ExternalButton(externalDispatcher)
    val floor1: Floor = Floor(1,externalButton, externalButton)
    val floor2: Floor = Floor(2,externalButton, externalButton)
    val floor3 : Floor = Floor(3,externalButton, externalButton)
    val floor4 : Floor = Floor(4,externalButton, externalButton)
    val floor5 : Floor = Floor(5,externalButton, externalButton)
    val floors = listOf(floor1, floor2, floor3, floor4, floor5)

    val building: Building = Building(floors)
    Thread(controller1, "Elevator-1").start()
    Thread(controller2, "Elevator-2").start()
    building.floors.get(2).pressUpButton()
    Thread.sleep(5);
    building.floors.get(4).pressDownButton();
    Thread.sleep(5);
    internalButton_for_elevator1.pressButton(3);
    Thread.sleep(5);

}