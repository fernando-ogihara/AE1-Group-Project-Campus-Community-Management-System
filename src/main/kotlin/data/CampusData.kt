package data

import model.Event
import model.Reservation
import model.Student

// Shared data lists for the whole application
object CampusData {
    val students: MutableList<Student> = getSeedStudents()
    val reservations: MutableList<Reservation> = getSeedReservations()
    val events: MutableList<Event> = getSeedEvents()
}
