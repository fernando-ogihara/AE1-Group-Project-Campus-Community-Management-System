package ui

import model.Event
import model.EventStatus
import service.EventService

fun printEvent(event: Event) {
    println("--------------------")
    println("Id: " + event.id)
    println("Title: " + event.title)
    println("Category: " + event.category)
    println("Organiser: " + event.organiser)
    println("Date: " + event.getDateText())
    println("Time: " + event.getTimeText())
    println("Location: " + event.location)
    println("Max capacity: " + event.maxCapacity)
    println("Reservations: " + EventService.countSeatsTaken(event))
    println("Remaining capacity: " + EventService.getRemainingSeats(event))
    println("Status: " + statusToText(EventService.getDisplayStatus(event)))
}

fun statusToText(status: EventStatus): String {
    if (status == EventStatus.UPCOMING) return "Upcoming"
    if (status == EventStatus.FULL) return "Full"
    if (status == EventStatus.COMPLETED) return "Completed"
    return "Cancelled"
}
