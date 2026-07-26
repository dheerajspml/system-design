package org.parkingLot.parkinglot

import org.parkingLot.entity.Vehicle
import org.parkingLot.payment.Payment
import org.parkingLot.ticket.Ticket

class ParkingLot(
    val parkingBuilding: ParkingBuilding,
    val entranceGate: EntranceGate,
    val exitGate: ExitGate
) {

    fun vehicleArrive(vehicle: Vehicle) : Ticket{
        return  entranceGate.enter(parkingBuilding,vehicle)
    }

    fun vehicleExit(ticket: Ticket, payment: Payment) {
        exitGate.completeExit(parkingBuilding, ticket,payment )
    }

}