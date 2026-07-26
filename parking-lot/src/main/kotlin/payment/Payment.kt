package org.parkingLot.payment

interface Payment {
    fun pay(amount: Double): Boolean
}