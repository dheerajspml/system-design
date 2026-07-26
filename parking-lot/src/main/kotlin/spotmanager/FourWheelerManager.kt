package org.parkingLot.spotmanager

import org.parkingLot.entity.ParkingSpot
import org.parkingLot.strategy.ParkingSpotLookUpStrategy
import sun.util.resources.Bundles
import java.util.concurrent.locks.ReentrantLock

class FourWheelerManager(
    private val parkingSpots: List<ParkingSpot>,
    private val strategy: ParkingSpotLookUpStrategy,
    private val lock: ReentrantLock = ReentrantLock()
) : ParkingSpotManager(
    parkingSpots,
    strategy,
    lock,
)