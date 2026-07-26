package org.parkingLot.strategy

import org.parkingLot.entity.ParkingSpot

interface ParkingSpotLookUpStrategy {
    fun selectSpot(parkingSpots: List<ParkingSpot>): ParkingSpot?
}