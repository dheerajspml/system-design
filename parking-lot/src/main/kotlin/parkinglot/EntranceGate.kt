package org.parkingLot.parkinglot

import org.parkingLot.entity.Vehicle
import org.parkingLot.ticket.Ticket

class EntranceGate {
    fun enter( parkingBuilding: ParkingBuilding, vehicle: Vehicle): Ticket {
       return parkingBuilding.allocate(vehicle)
    }
}