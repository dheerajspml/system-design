package org.parkingLot.payment

class CashPayment: Payment {
    override fun pay(amount: Double): Boolean{
        System.out.println("cash paid amount $amount")
        return true
    }
}