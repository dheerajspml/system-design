package org.parkingLot.parkinglot

import org.parkingLot.entity.ParkingSpot
import org.parkingLot.enums.VehicleType
import org.parkingLot.spotmanager.ParkingSpotManager

class ParkingLevel(
    val levelNumber: Int,
    val managers: Map<VehicleType, ParkingSpotManager>
) {
    fun hasAvailability(vehicleType: VehicleType): Boolean {
        val manager: ParkingSpotManager? = managers.get(vehicleType)
        return manager != null && manager.hasFreeSpots()
    }

    fun park(vehicleType: VehicleType): ParkingSpot? {
        val manager: ParkingSpotManager? = managers.get(vehicleType)
        if (manager == null) {
            throw IllegalArgumentException("No parking spots found for vehicle type $vehicleType")
        }
        return manager.park()
    }

    fun unpark(
        parkingSpot: ParkingSpot,
        vehicleType: VehicleType
    ) {
        val manager: ParkingSpotManager? = managers.get(vehicleType)
        manager?.unPark(parkingSpot)
    }

}