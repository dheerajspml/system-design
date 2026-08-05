package org.rentalCar.payment

import org.rentalCar.enums.PaymentMode
import java.util.Date

class Payment(
    val paymentId: String,
    val billId: String,
    val amountPaid: Double,
    val paymentMode: PaymentMode,
    val paymentDate: Date = Date()
)