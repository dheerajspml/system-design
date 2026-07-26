package org.parkingLot.parkinglot

import org.parkingLot.entity.Vehicle
import org.parkingLot.ticket.Ticket
import java.time.LocalDateTime

class ParkingBuilding(
    private val levels: List<ParkingLevel>
)  {
    fun allocate(vehicle: Vehicle): Ticket{
        for (level in levels) {
            val parkingSpot = level.park(vehicle.vehicleType) ?: continue
            System.out.println("Your ticket data is: ${parkingSpot.spotId} vehicle Type is: ${vehicle.vehicleType} " +
                    "entry time ${LocalDateTime.now()}")
            return Ticket(vehicle, level, parkingSpot, LocalDateTime.now())
        }
        throw IllegalArgumentException("parking full ")
    }

    fun release(ticket: Ticket){
       val level = ticket.parkingLevel
        level.unpark(ticket.parkingSpot, ticket.vehicle.vehicleType,)
    }

}