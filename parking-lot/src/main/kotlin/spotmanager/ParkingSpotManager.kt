package org.parkingLot.spotmanager

import org.parkingLot.entity.ParkingSpot
import org.parkingLot.strategy.ParkingSpotLookUpStrategy
import java.util.concurrent.locks.ReentrantLock
import kotlin.concurrent.withLock

abstract class ParkingSpotManager(
    private val parkingSpots: List<ParkingSpot>,
    private val strategy: ParkingSpotLookUpStrategy,
    private val lock: ReentrantLock = ReentrantLock()
) {
    fun park(): ParkingSpot? {
        lock.lock()
        try {
            val parkingSpot: ParkingSpot? = strategy.selectSpot(parkingSpots)
            if (parkingSpot == null) return null
            parkingSpot.occupySpot()
            return parkingSpot
        } finally {
            lock.unlock()
        }
    }

    fun unPark(parkingSpot: ParkingSpot) {
        lock.lock()
        try {
            parkingSpot.releaseSpot()
        } finally {
            lock.unlock()
        }
    }

    fun hasFreeSpots(): Boolean {
        lock.lock()
        try {
            return parkingSpots.any { parkingSpot -> parkingSpot.isSpotFree() }
        } finally {
            lock.unlock()
        }
    }
}