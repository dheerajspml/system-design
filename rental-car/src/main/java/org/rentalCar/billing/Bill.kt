package org.rentalCar.billing

class Bill(
    val billId: String,
    val reservationId: String,
    val totalBillAmount: Double,
    var isBillPaid: Boolean = false,
)