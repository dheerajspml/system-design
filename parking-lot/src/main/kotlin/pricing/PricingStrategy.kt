package org.parkingLot.pricing

import org.parkingLot.ticket.Ticket

interface PricingStrategy {
    fun calculate(ticket: Ticket) : Double
}