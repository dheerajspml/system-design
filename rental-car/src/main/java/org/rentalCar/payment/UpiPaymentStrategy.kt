package org.rentalCar.payment

import org.rentalCar.billing.Bill
import org.rentalCar.enums.PaymentMode
import java.util.Date
import java.util.concurrent.atomic.AtomicInteger

class UpiPaymentStrategy : PaymentStrategy {
    private val paymentIdGenerator = AtomicInteger(10000)
    override fun makePayment(bill: Bill, amount: Double): Payment {
        val payment  = Payment(
            paymentId= paymentIdGenerator.getAndIncrement().toString(),
            billId = bill.billId,
            amountPaid = amount,
            paymentMode = PaymentMode.UPI,
            paymentDate = Date()

        )
        bill.isBillPaid=true
        return payment
    }
}