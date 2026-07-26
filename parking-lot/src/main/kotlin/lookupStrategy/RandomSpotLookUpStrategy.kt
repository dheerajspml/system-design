package org.parkingLot.lookupStrategy

import org.parkingLot.entity.ParkingSpot
import org.parkingLot.strategy.ParkingSpotLookUpStrategy

class RandomSpotLookUpStrategy() : ParkingSpotLookUpStrategy {
    override fun selectSpot(parkingSpots: List<ParkingSpot>): ParkingSpot? {
        for (parkingSpot in parkingSpots) {
            if (parkingSpot.isSpotFree()) return parkingSpot
        }
        return null
    }
}