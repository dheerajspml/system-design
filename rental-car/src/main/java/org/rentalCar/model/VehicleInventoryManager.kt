package org.rentalCar.model

import org.rentalCar.Entity.DateInterval
import org.rentalCar.Entity.Vehicle
import org.rentalCar.enums.VehicleStatus
import org.rentalCar.enums.VehicleType
import org.rentalCar.reservation.ReservationRepository
import java.time.LocalDate
import java.util.ArrayList
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.locks.ReentrantLock
import java.util.stream.Collectors
import kotlin.collections.List
import kotlin.collections.MutableList


class VehicleInventoryManager(
    private var vehiclesHashMap: ConcurrentHashMap<String, Vehicle>,
    private var bookingIdHashMap: ConcurrentHashMap<String, MutableList<String>>,
    private val reservationRepository: ReservationRepository,
    private val vehiclesLock: ConcurrentHashMap<String, ReentrantLock>

) {

    private fun lockForVehicle(vehicleId: String): ReentrantLock? {
        vehiclesLock.putIfAbsent(vehicleId.toString(), ReentrantLock())
        return vehiclesLock.get(vehicleId.toString())
    }

    fun addVehicle(vehicle: Vehicle) {
        vehiclesHashMap.put(vehicle.vehicleId, vehicle)
    }

    fun getVehicle(vehicleId: String): Vehicle {
        return vehiclesHashMap[vehicleId] ?: throw IllegalArgumentException("Vehicle not found: $vehicleId")
    }

    fun isAvailable(vehicleId: String, from: LocalDate?, to: LocalDate?): Boolean {
        val vehicle = vehiclesHashMap.get(vehicleId) ?: return false
        if (vehicle.vehicleStatus == VehicleStatus.MAINTENANCE) {
            return false
        }
        val requested = DateInterval(from, to)
        val reservationIds: List<String>? = bookingIdHashMap.get(vehicleId)
        if (reservationIds == null || reservationIds.isEmpty()) {
            return true
        }
        for (reservationID in reservationIds) {
            val reservation = reservationRepository.findById(reservationID)
            val bookedFrom = reservation.bookedFrom
            val bookedTill = reservation.bookedUntil
            val bookedInterval = DateInterval(bookedFrom, bookedTill)
            if (bookedInterval.overlaps(requested)) {
                return false
            }
        }
        return true
    }

    fun bookVehicle(vehicleId: String, reservationId: String, from: LocalDate, to: LocalDate): Boolean {
        val lock = lockForVehicle(vehicleId)
        lock?.lock()
        try {
            if (!isAvailable(vehicleId, from, to)) {
                return false
            }
            bookingIdHashMap.putIfAbsent(vehicleId, ArrayList())
            bookingIdHashMap.get(vehicleId)?.add(reservationId)
            vehiclesHashMap.get(vehicleId)?.vehicleStatus = VehicleStatus.BOOKED
            return true

        } finally {
            lock?.unlock()
        }
        return false
    }

    fun releaseVehicle(vehicleId: String, reservationId: String) {

        val lock: ReentrantLock? = lockForVehicle(vehicleId)
        lock?.lock()
        try {
            val ids: MutableList<String> = bookingIdHashMap[reservationId]!!
            if (!ids.isEmpty()) {
                ids.remove(reservationId)
            }
            val stillBooked: MutableList<String> = bookingIdHashMap[vehicleId]!!
            if (stillBooked == null || stillBooked.isEmpty()) {
                vehiclesHashMap.get(vehicleId)?.vehicleStatus = VehicleStatus.AVAILABLE
            }
        } finally {
            lock?.unlock()
        }
    }

    fun getAvailableVehicles(
        type: VehicleType?,
        from: LocalDate?,
        to: LocalDate?
    ): MutableList<Vehicle?> {
        val result = vehiclesHashMap.values.stream()
            .filter { it.vehicleType == type }
            .filter { isAvailable(it.vehicleId, from, to) }
            .collect(Collectors.toList())
        return result
    }


}