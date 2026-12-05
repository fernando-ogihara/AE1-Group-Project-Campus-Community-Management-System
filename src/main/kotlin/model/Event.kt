package model

import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.util.Locale

class Event(
    val id: String,
    var title: String,
    var category: String,
    var organiser: String,
    var date: LocalDate,
    var time: LocalTime,
    var location: String,
    var maxCapacity: Int,
    var status: EventStatus
) {
    // date as text like 14 Oct 2026
    fun getDateText(): String {
        val formatter = DateTimeFormatter.ofPattern("dd MMM yyyy", Locale.ENGLISH)
        return date.format(formatter)
    }

    fun getTimeText(): String {
        val formatter = DateTimeFormatter.ofPattern("HH:mm")
        return time.format(formatter)
    }
}
