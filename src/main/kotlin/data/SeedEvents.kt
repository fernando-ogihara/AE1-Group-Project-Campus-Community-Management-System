package data

import model.Event
import model.EventStatus
import java.time.LocalDate
import java.time.LocalTime

fun getSeedEvents(): MutableList<Event> {
    val list = mutableListOf<Event>()
    list.add(Event("E001", "Python Coding Workshop", "Academic", "Helen Moore", LocalDate.of(2026, 10, 14), LocalTime.of(14, 0), "Computing Lab B12", 6, EventStatus.UPCOMING))
    list.add(Event("E002", "Five-a-Side Football", "Sports", "Alex Turner", LocalDate.of(2026, 10, 16), LocalTime.of(17, 0), "Sports Hall", 4, EventStatus.UPCOMING))
    list.add(Event("E003", "Careers in Technology", "Careers", "Rachel Adams", LocalDate.of(2026, 10, 20), LocalTime.of(13, 0), "Lecture Hall 2", 6, EventStatus.UPCOMING))
    list.add(Event("E004", "Student Wellbeing Workshop", "Wellbeing", "Sarah Lewis", LocalDate.of(2026, 10, 5), LocalTime.of(11, 0), "Room C05", 5, EventStatus.COMPLETED))
    list.add(Event("E005", "Community Volunteering Day", "Volunteering", "James Wilson", LocalDate.of(2026, 10, 2), LocalTime.of(9, 0), "Community Hub", 6, EventStatus.COMPLETED))
    list.add(Event("E006", "International Students Social", "Social", "Maria Costa", LocalDate.of(2026, 10, 18), LocalTime.of(18, 0), "Student Union", 5, EventStatus.CANCELLED))
    return list
}
