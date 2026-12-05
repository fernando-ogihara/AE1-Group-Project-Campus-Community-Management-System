package ui

import model.Event
import model.EventStatus
import service.EventService

class AdminMenu {

    fun show() {
        var running = true
        while (running) {
            println()
            println("=== ADMIN MENU ===")
            println("1 View events")
            println("2 Add event")
            println("3 Modify event")
            println("4 Cancel event")
            println("0 Back")
            print("Choose: ")
            val input = readlnOrNull()

            if (input == "1") {
                showViewEventsMenu()
            } else if (input == "2") {
                addEventOption()
            } else if (input == "3") {
                modifyEventOption()
            } else if (input == "4") {
                cancelEventOption()
            } else if (input == "0") {
                running = false
            } else {
                println("Wrong option, try again")
            }
        }
    }

    private fun showViewEventsMenu() {
        var running = true
        while (running) {
            println()
            println("--- VIEW EVENTS ---")
            println("1 All")
            println("2 Upcoming")
            println("3 Completed")
            println("4 Cancelled")
            println("0 Back")
            print("Choose: ")
            val input = readlnOrNull()

            if (input == "1") {
                printEventList(EventService.getAllEvents())
            } else if (input == "2") {
                printEventList(EventService.getUpcomingEvents())
            } else if (input == "3") {
                printEventList(EventService.getCompletedEvents())
            } else if (input == "4") {
                printEventList(EventService.getCancelledEvents())
            } else if (input == "0") {
                running = false
            } else {
                println("Wrong option, try again")
            }
        }
    }

    private fun printEventList(list: MutableList<Event>) {
        if (list.size == 0) {
            println("No events found")
            return
        }
        for (item in list) {
            printEvent(item)
        }
    }

    // task 5 - add
    private fun addEventOption() {
        println("--- ADD EVENT ---")
        val title = readText("Title: ")
        val category = readText("Category: ")
        val organiser = readText("Organiser: ")
        val date = readDate("Date (like 14 Oct 2026): ")
        val time = readTime("Time (HH:mm): ")
        val location = readText("Location: ")
        val capacity = readNumber("Max capacity: ")

        val event = EventService.addEvent(title, category, organiser, date, time, location, capacity)
        println("Event added!")
        printEvent(event)
    }

    // task 5 - modify
    private fun modifyEventOption() {
        println("--- MODIFY EVENT ---")
        printEventList(EventService.getAllEvents())
        val id = readText("Event id: ")
        val event = EventService.findEventById(id)
        if (event == null) {
            println("Event not found")
            return
        }
        if (event.status != EventStatus.UPCOMING) {
            println("Only upcoming events can be modified")
            return
        }

        println("Press enter to keep the old value")
        var title = event.title
        val newTitle = readOptionalText("Title (" + event.title + "): ")
        if (newTitle != null) title = newTitle

        var category = event.category
        val newCategory = readOptionalText("Category (" + event.category + "): ")
        if (newCategory != null) category = newCategory

        var organiser = event.organiser
        val newOrganiser = readOptionalText("Organiser (" + event.organiser + "): ")
        if (newOrganiser != null) organiser = newOrganiser

        var date = event.date
        val newDate = readOptionalDate("Date (" + event.getDateText() + "): ")
        if (newDate != null) date = newDate

        var time = event.time
        val newTime = readOptionalTime("Time (" + event.getTimeText() + "): ")
        if (newTime != null) time = newTime

        var location = event.location
        val newLocation = readOptionalText("Location (" + event.location + "): ")
        if (newLocation != null) location = newLocation

        var capacity = event.maxCapacity
        val newCapacity = readOptionalNumber("Max capacity (" + event.maxCapacity + "): ")
        if (newCapacity != null) capacity = newCapacity

        val ok = EventService.updateEvent(event, title, category, organiser, date, time, location, capacity)
        if (ok) {
            println("Event updated!")
            printEvent(event)
        } else {
            println("Cant update: capacity is lower than the seats already taken")
        }
    }

    // task 6 - cancel
    private fun cancelEventOption() {
        println("--- CANCEL EVENT ---")
        printEventList(EventService.getUpcomingEvents())
        val id = readText("Event id: ")
        val event = EventService.findEventById(id)
        if (event == null) {
            println("Event not found")
            return
        }

        val answer = readText("Are you sure? (y/n): ")
        if (answer.lowercase() != "y") {
            println("Ok, nothing was cancelled")
            return
        }

        val ok = EventService.cancelEvent(event)
        if (ok) {
            val count = EventService.countEventCancelledReservations(event)
            println("Event cancelled. Reservations changed to Event Cancelled: " + count)
        } else {
            println("This event cant be cancelled (only upcoming ones)")
        }
    }
}
