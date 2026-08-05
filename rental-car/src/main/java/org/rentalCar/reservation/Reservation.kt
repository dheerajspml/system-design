package org.rentalCar.reservation

import org.rentalCar.enums.ReservationStatus
import org.rentalCar.enums.ReservationType
import java.time.LocalDate
import java.util.Date

class Reservation(
    val reservationId: String,
    val vehicleId: String,
    val userId: String,
    val bookedFrom: LocalDate,
    val bookedUntil: LocalDate,
    val reservationDate: LocalDate = LocalDate.now(),
    val reservationType: ReservationType,
    var reservationStatus: ReservationStatus = ReservationStatus.IN_PROGRESS,
)