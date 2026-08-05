package org.rentalCar.Entity

import com.sun.org.apache.bcel.internal.util.Args.require
import java.time.LocalDate

data class DateInterval(
    val from: LocalDate,
    val to: LocalDate

) {
    fun overlaps(other: DateInterval): Boolean =
        !(to.isBefore(other.from) || from.isAfter(other.to))
}