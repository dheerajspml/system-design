package org.rentalCar.payment

import org.rentalCar.billing.Bill

interface PaymentStrategy {
    fun makePayment(bill: Bill, amount: Double): Payment
}