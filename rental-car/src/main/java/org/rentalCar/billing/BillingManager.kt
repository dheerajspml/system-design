package org.rentalCar.billing

import org.rentalCar.Entity.Vehicle
import org.rentalCar.reservation.Reservation
import java.util.concurrent.ConcurrentHashMap

class BillingManager(
    private val strategy: BillingStrategy,
    private val bills : ConcurrentHashMap<String, Bill>,

){
    fun generateBill (reservation : Reservation) {
        strategy.generateBill(reservation)
    }
}