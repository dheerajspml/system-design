package org.parkingLot.entity

class ParkingSpot(
    val spotId: String,
    private var isFree: Boolean = true,
) {
    fun isSpotFree(): Boolean {
        return isFree
    }

    fun occupySpot() {
        isFree = false
    }

    fun releaseSpot() {
        isFree = true
    }
}