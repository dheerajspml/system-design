package org.rentalCar.model

import org.rentalCar.billing.BillingManager
import org.rentalCar.payment.PaymentManager
import org.rentalCar.reservation.ReservationManager
import java.lang.reflect.AccessFlag

class Stores(
    val storeId: String,
    val location : AccessFlag.Location,
    val billingManager: BillingManager,
    val paymentManager: PaymentManager,
    val vehicleInventoryManager: VehicleInventoryManager,
    val reservationManager: ReservationManager

) {
}