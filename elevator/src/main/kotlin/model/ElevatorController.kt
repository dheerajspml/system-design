package org.elevator.model

import org.elevator.enums.ElevatorDirection
import java.util.PriorityQueue

class ElevatorController(
    val elevatorCar: ElevatorCar,
    val upMinPQ: PriorityQueue<Int> = PriorityQueue(),
    val downMaxPQ: PriorityQueue<Int> = PriorityQueue(),

    ) : Runnable {
    
    fun submitRequest(destinationFloor: Int) {
        enqueueRequest(destinationFloor)
    }

    private val lock = Any()

    private fun enqueueRequest(destinationFloor: Int) {
        synchronized(lock) {
            println("Request: $destinationFloor accepted by elevator ${elevatorCar.id}")

            if (destinationFloor == elevatorCar.nextFloorStoppage) return

            if (destinationFloor >= elevatorCar.nextFloorStoppage) {
                if (!upMinPQ.contains(destinationFloor)) {
                    upMinPQ.add(destinationFloor)
                }
            } else {
                if (!downMaxPQ.contains(destinationFloor)) {
                    downMaxPQ.add(destinationFloor)
                }
            }

            (lock as java.lang.Object).notifyAll()
        }
    }

    override fun run() {
        controlElevator()
    }

   private fun controlElevator() {
        while (true) {
            synchronized(lock) {
                while (upMinPQ.isEmpty() && downMaxPQ.isEmpty()) {
                    try {
                        System.out.println("elevator:" + elevatorCar.id + " is IDLE");
                        elevatorCar.movingDirection = ElevatorDirection.IDLE;
                        (lock as java.lang.Object).wait()
                    } catch (e: InterruptedException) {
                        Thread.currentThread().interrupt();
                        return
                    }
                }
            }

            while (upMinPQ.isNotEmpty()) {
                val floor = upMinPQ.poll()
                System.out.println("Serving floor: " + floor + " by elevator:" + elevatorCar.id + " currentFloor: " + elevatorCar.currentFloor);
                elevatorCar.moveElevator(floor);
            }
            while (downMaxPQ.isNotEmpty()) {
                val floor = downMaxPQ.poll()
                System.out.println("Serving floor: " + floor + " by elevator:" + elevatorCar.id + " currentFloor: " + elevatorCar.currentFloor);
                elevatorCar.moveElevator(floor);
            }
        }


    }
}