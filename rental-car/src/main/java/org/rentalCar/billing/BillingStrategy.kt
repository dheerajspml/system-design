package org.rentalCar.billing

import org.rentalCar.reservation.Reservation

interface BillingStrategy {
    fun generateBill(reservation: Reservation):Bill
}