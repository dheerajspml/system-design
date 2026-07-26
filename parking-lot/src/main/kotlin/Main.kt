package org.parkingLot

import org.parkingLot.entity.ParkingSpot
import org.parkingLot.entity.Vehicle
import org.parkingLot.enums.VehicleType
import org.parkingLot.lookupStrategy.RandomSpotLookUpStrategy
import org.parkingLot.parkinglot.EntranceGate
import org.parkingLot.parkinglot.ExitGate
import org.parkingLot.parkinglot.ParkingBuilding
import org.parkingLot.parkinglot.ParkingLevel
import org.parkingLot.parkinglot.ParkingLot
import org.parkingLot.payment.CashPayment
import org.parkingLot.pricing.CostComputation
import org.parkingLot.pricing.FixedPriceStrategy
import org.parkingLot.spotmanager.FourWheelerManager
import org.parkingLot.spotmanager.ParkingSpotManager
import org.parkingLot.spotmanager.TwoWheelerManager
import org.parkingLot.strategy.ParkingSpotLookUpStrategy

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
fun main() {
    val strategy: ParkingSpotLookUpStrategy = RandomSpotLookUpStrategy()

    val levelOneManagers: Map<VehicleType, ParkingSpotManager> = mapOf(
        VehicleType.TWO_WHEELER to TwoWheelerManager(
            listOf(
                ParkingSpot("L1-S1"),
                ParkingSpot("L1-S2")
            ),
            strategy
        ),
        VehicleType.FOUR_WHEELER to FourWheelerManager(
            listOf(ParkingSpot("L1-S3")),
            strategy
        )
    )
    val level1 = ParkingLevel(1, levelOneManagers)
    val levelTwoManagers: Map<VehicleType, ParkingSpotManager> = mapOf(
        VehicleType.TWO_WHEELER to TwoWheelerManager(
            listOf(ParkingSpot("L2-S1")),
            strategy
        ),
        VehicleType.FOUR_WHEELER to FourWheelerManager(
            listOf(
                ParkingSpot("L2-S2"),
                ParkingSpot("L2-S3")
            ),
            strategy
        )
    )
    val level2 = ParkingLevel(2, levelTwoManagers)

    val parkingBuilding = ParkingBuilding(
        levels = listOf(level1, level2)
    )
    val parkingLot = ParkingLot(
        parkingBuilding = parkingBuilding,
        entranceGate = EntranceGate(),
        exitGate = ExitGate(CostComputation(FixedPriceStrategy()))
    )
    val bike = Vehicle("BIKE-101", VehicleType.TWO_WHEELER)
    val car = Vehicle("CAR-201", VehicleType.FOUR_WHEELER)
    val ticket1 = parkingLot.vehicleArrive(bike)
    val ticket2 = parkingLot.vehicleArrive(car)

    parkingLot.vehicleExit(ticket1, CashPayment())
}