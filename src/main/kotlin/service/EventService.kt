package service

import data.CampusData
import model.Event
import model.EventStatus
import model.ReservationStatus
import java.time.LocalDate
import java.time.LocalTime

object EventService {

    fun getAllEvents(): MutableList<Event> {
        return CampusData.events
    }

    fun getUpcomingEvents(): MutableList<Event> {
        return getEventsByStatus(EventStatus.UPCOMING)
    }

    fun getCompletedEvents(): MutableList<Event> {
        return getEventsByStatus(EventStatus.COMPLETED)
    }

    fun getCancelledEvents(): MutableList<Event> {
        return getEventsByStatus(EventStatus.CANCELLED)
    }

    // helper for the 3 functions above
    private fun getEventsByStatus(status: EventStatus): MutableList<Event> {
        val result = mutableListOf<Event>()
        for (event in CampusData.events) {
            if (event.status == status) {
                result.add(event)
            }
        }
        return result
    }

    fun countSeatsTaken(event: Event): Int {
        var count = 0
        for (item in CampusData.reservations) {
            if (item.eventId == event.id) {
                if (item.status == ReservationStatus.ACTIVE || item.status == ReservationStatus.COMPLETED) {
                    count++
                }
            }
        }
        return count
    }

    fun getRemainingSeats(event: Event): Int {
        return event.maxCapacity - countSeatsTaken(event)
    }

    // FULL is not stored, we work it out here
    fun getDisplayStatus(event: Event): EventStatus {
        if (event.status == EventStatus.UPCOMING && getRemainingSeats(event) == 0) {
            return EventStatus.FULL
        }
        return event.status
    }

    fun addEvent(
        title: String, category: String, organiser: String,
        date: LocalDate, time: LocalTime, location: String, maxCapacity: Int
    ): Event {
        val id = createNextId()
        val event = Event(id, title, category, organiser, date, time, location, maxCapacity, EventStatus.UPCOMING)
        CampusData.events.add(event)
        return event
    }

    // E006 -> E007 (uses the last id in the list)
    private fun createNextId(): String {
        var number = 0
        if (CampusData.events.size > 0) {
            val lastId = CampusData.events[CampusData.events.size - 1].id
            number = lastId.substring(1).toInt()
        }
        number++
        return "E" + number.toString().padStart(3, '0')
    }

    fun findEventById(id: String): Event? {
        for (event in CampusData.events) {
            if (event.id.equals(id, ignoreCase = true)) {
                return event
            }
        }
        return null
    }

    // returns false if the rules say no
    fun updateEvent(
        event: Event, title: String, category: String, organiser: String,
        date: LocalDate, time: LocalTime, location: String, maxCapacity: Int
    ): Boolean {
        if (event.status != EventStatus.UPCOMING) {
            return false
        }
        if (maxCapacity < countSeatsTaken(event)) {
            return false
        }
        event.title = title
        event.category = category
        event.organiser = organiser
        event.date = date
        event.time = time
        event.location = location
        event.maxCapacity = maxCapacity
        return true
    }

    fun cancelEvent(event: Event): Boolean {
        if (event.status != EventStatus.UPCOMING) {
            return false
        }
        event.status = EventStatus.CANCELLED
        for (item in CampusData.reservations) {
            if (item.eventId == event.id && item.status == ReservationStatus.ACTIVE) {
                item.status = ReservationStatus.EVENT_CANCELLED
            }
        }
        return true
    }

    // how many reservations are Event Cancelled for this event
    fun countEventCancelledReservations(event: Event): Int {
        var count = 0
        for (item in CampusData.reservations) {
            if (item.eventId == event.id && item.status == ReservationStatus.EVENT_CANCELLED) {
                count++
            }
        }
        return count
    }
}
