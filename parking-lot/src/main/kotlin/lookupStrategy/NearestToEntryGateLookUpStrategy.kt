package org.parkingLot.lookupStrategy

import org.parkingLot.entity.ParkingSpot
import org.parkingLot.strategy.ParkingSpotLookUpStrategy

class NearestToEntryGateLookUpStrategy(
    private val parkingSpots: List<ParkingSpot>,
) : ParkingSpotLookUpStrategy {

    override fun selectSpot(parkingSpots: List<ParkingSpot>): ParkingSpot? {
        TODO("Not yet implemented")
    }
}