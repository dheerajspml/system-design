package org.parkingLot.spotmanager

import org.parkingLot.entity.ParkingSpot
import org.parkingLot.strategy.ParkingSpotLookUpStrategy
import java.util.concurrent.locks.ReentrantLock

class TwoWheelerManager(
    private val parkingSpots: List<ParkingSpot>,
    private val strategy: ParkingSpotLookUpStrategy,
    private val lock: ReentrantLock = ReentrantLock()
) : ParkingSpotManager(
    parkingSpots,
    strategy,
    lock
)