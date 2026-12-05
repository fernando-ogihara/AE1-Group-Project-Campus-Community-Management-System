package service

import data.CampusData
import model.Event
import java.time.LocalDate

// search fn, each one gives back a list of matching events

fun searchByTitle(text: String): MutableList<Event> {
    val result = mutableListOf<Event>()
    val search = text.trim().lowercase()

    for (item in CampusData.events) {
        if (item.title.lowercase().contains(search)) {
            result.add(item)
        }
    }
    return result
}

fun searchByCategory(text: String): MutableList<Event> {
    val result = mutableListOf<Event>()
    val search = text.trim().lowercase()

    for (item in CampusData.events) {
        if (item.category.lowercase().contains(search)) {
            result.add(item)
        }
    }
    return result
}

fun searchByOrganiser(text: String): MutableList<Event> {
    val result = mutableListOf<Event>()
    val search = text.trim().lowercase()

    for (item in CampusData.events) {
        if (item.organiser.lowercase().contains(search)) {
            result.add(item)
        }
    }
    return result
}

fun searchByDate(date: LocalDate): MutableList<Event> {
    val result = mutableListOf<Event>()

    for (item in CampusData.events) {
        if (item.date == date) {
            result.add(item)
        }
    }
    return result
}
