package org.rentalCar.payment

import org.rentalCar.billing.Bill
import java.util.concurrent.ConcurrentHashMap

class PaymentManager(
    val strategy: PaymentStrategy,
    val payments : ConcurrentHashMap<String, Payment> = ConcurrentHashMap(),

) {
    fun makePayment(bill: Bill, amount: Double): Payment {
       return strategy.makePayment(bill, amount)
    }
}