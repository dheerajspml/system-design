package org.parkingLot.pricing

import org.parkingLot.ticket.Ticket

class CostComputation (
    private val strategy: PricingStrategy,
){
    fun compute(ticket: Ticket): Double {
        return strategy.calculate(ticket)
    }
}