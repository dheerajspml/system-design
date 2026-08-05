package org.rentalCar.billing

import org.rentalCar.Entity.Vehicle
import org.rentalCar.model.VehicleInventoryManager
import org.rentalCar.reservation.Reservation
import java.time.temporal.ChronoUnit
import java.util.concurrent.atomic.AtomicInteger

class DailyBillingStrategy (
    private val vehicleInventoryManager: VehicleInventoryManager
): BillingStrategy {
    private val billingIdGenerator = AtomicInteger(10000)
    override fun generateBill(reservation: Reservation): Bill {
        val days : Long =  ChronoUnit.DAYS.between(
            reservation.bookedFrom,
            reservation.bookedUntil
        ) + 1;
        val vehicle : Vehicle =vehicleInventoryManager.getVehicle(reservation.vehicleId)
        val rate : Double = vehicle.dailyRentCost
        val total : Double= rate*days
        return Bill(
            billingIdGenerator.getAndIncrement().toString(),
            reservation.reservationId,
            total,
        )

    }
}