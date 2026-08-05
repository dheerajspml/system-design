package org.rentalCar.Entity

import org.rentalCar.enums.VehicleStatus
import org.rentalCar.enums.VehicleType

class Vehicle(
    val vehicleId: String,
    val vehicleType: VehicleType,
    val dailyRentCost: Double,
    var vehicleStatus: VehicleStatus,
)
