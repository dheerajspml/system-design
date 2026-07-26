package org.parkingLot.pricing

import org.parkingLot.ticket.Ticket

class FixedPriceStrategy : PricingStrategy {
    override fun calculate(ticket: Ticket): Double {
        return  100.0
    }
}