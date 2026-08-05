package org.rentalCar.reservation

import org.rentalCar.Entity.User
import org.rentalCar.enums.ReservationStatus
import org.rentalCar.enums.ReservationType
import org.rentalCar.model.VehicleInventoryManager
import java.time.LocalDate
import java.util.Date
import java.util.concurrent.atomic.AtomicInteger


class ReservationManager(
    var vehicleInventoryManager: VehicleInventoryManager,
    var reservationRepository: ReservationRepository
) {
    private val reservationIdGenerator = AtomicInteger(10000)

    fun createReservation(
        vehicleID: String,
        user: User,
        fromDate: LocalDate,
        toDate: LocalDate,
        reservationType: ReservationType
    ): Reservation {
        val reservationId = reservationIdGenerator.getAndIncrement().toString();
        val reserved = vehicleInventoryManager.bookVehicle(vehicleID, reservationId, fromDate, toDate)
        if (!reserved) {
            throw RuntimeException("Vehicle not available for selected dates");
        }
        val reservation = Reservation(
            reservationId,
            vehicleID,
            user.userId,
            fromDate,
            toDate,
            reservationType = reservationType
        )
        reservationRepository.save(reservation)
        return reservation
    }

    fun cancelReservation(reservationId: String) {
        val r = reservationRepository.findById(reservationId)
        vehicleInventoryManager.releaseVehicle(r.vehicleId, r.reservationId)
        reservationRepository.remove(r.reservationId)
    }

    fun startTrip(reservationId: String) {
        val r = reservationRepository.findById(reservationId)
        r.reservationStatus = ReservationStatus.IN_USED
    }

    fun submitVehicle(reservationId: String) {
        val r = reservationRepository.findById(reservationId)
        r.reservationStatus = ReservationStatus.COMPLETED
        vehicleInventoryManager.releaseVehicle(r.vehicleId, r.reservationId)
    }

    fun removeReservation(reservationId: String) {
        reservationRepository.remove(reservationId)
    }

}