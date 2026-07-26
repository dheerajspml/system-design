package org.parkingLot.parkinglot


import org.parkingLot.payment.Payment
import org.parkingLot.pricing.CostComputation
import org.parkingLot.ticket.Ticket


//based on ticket cost computation
//payment
//on payment success release spot
class ExitGate(
    private val costComputation: CostComputation
) {
    fun completeExit(parkingBuilding: ParkingBuilding,ticket: Ticket,payment: Payment){
        val amount = calculatePrice(ticket)
        val isPaymentSuccessful = payment.pay(amount)
        if(!isPaymentSuccessful) {
            throw RuntimeException("Payment failed exit denied")
        }
        parkingBuilding.release(ticket)
        System.out.println("Payment completed ..Gate opened")
    }
    private fun calculatePrice(ticket: Ticket):Double {
        return costComputation.compute(ticket)
    }
}