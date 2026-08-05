package org.rentalCar.reservation

class ReservationRepository(
    val reservationMap: MutableMap<String, Reservation>
) {
    fun save(reservation: Reservation) {
        reservationMap.put(reservation.reservationId, reservation);
    }

    fun findById(reservationID: String): Reservation {
        return reservationMap.get(reservationID)
            ?: throw IllegalArgumentException("Reservation not found: $reservationID")
    }

    fun remove(reservationId: String) {
        reservationMap.remove(reservationId)
    }
}