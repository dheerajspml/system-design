package org.parkingLot.ticket

import org.parkingLot.entity.ParkingSpot
import org.parkingLot.entity.Vehicle
import org.parkingLot.parkinglot.ParkingLevel
import java.time.LocalDateTime


class Ticket(
     val vehicle : Vehicle,
    val parkingLevel: ParkingLevel,
    val parkingSpot: ParkingSpot,
    val entryTime : LocalDateTime,
)