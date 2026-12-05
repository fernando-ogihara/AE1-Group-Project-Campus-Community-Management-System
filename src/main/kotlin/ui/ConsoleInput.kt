package ui

import java.time.LocalDate
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.util.Locale

fun readText(message: String): String {
    while (true) {
        print(message)
        val input = readlnOrNull()
        if (input != null && input.trim() != "") {
            return input.trim()
        }
        println("It cant be empty, try again")
    }
}

fun readNumber(message: String): Int {
    while (true) {
        print(message)
        val input = readlnOrNull()
        try {
            val number = input!!.trim().toInt()
            if (number > 0) {
                return number
            }
            println("Number must be bigger than 0")
        } catch (e: Exception) {
            println("Please type a whole number")
        }
    }
}

fun readDate(message: String): LocalDate {
    while (true) {
        print(message)
        val input = readlnOrNull()
        val result = parseDate(input)
        if (result != null) {
            return result
        }
        println("Wrong date, use a format like 14 Oct 2026")
    }
}

fun readTime(message: String): LocalTime {
    while (true) {
        print(message)
        val input = readlnOrNull()
        val result = parseTime(input)
        if (result != null) {
            return result
        }
        println("Wrong time, use HH:mm like 14:00")
    }
}

// the ones below are for editing: enter = keep old value (returns null)

fun readOptionalText(message: String): String? {
    print(message)
    val input = readlnOrNull()
    if (input == null || input.trim() == "") {
        return null
    }
    return input.trim()
}

fun readOptionalNumber(message: String): Int? {
    while (true) {
        print(message)
        val input = readlnOrNull()
        if (input == null || input.trim() == "") {
            return null
        }
        try {
            val number = input.trim().toInt()
            if (number > 0) {
                return number
            }
            println("Number must be bigger than 0")
        } catch (e: Exception) {
            println("Please type a whole number")
        }
    }
}

fun readOptionalDate(message: String): LocalDate? {
    while (true) {
        print(message)
        val input = readlnOrNull()
        if (input == null || input.trim() == "") {
            return null
        }
        val result = parseDate(input)
        if (result != null) {
            return result
        }
        println("Wrong date, use a format like 14 Oct 2026")
    }
}

fun readOptionalTime(message: String): LocalTime? {
    while (true) {
        print(message)
        val input = readlnOrNull()
        if (input == null || input.trim() == "") {
            return null
        }
        val result = parseTime(input)
        if (result != null) {
            return result
        }
        println("Wrong time, use HH:mm like 14:00")
    }
}

private fun parseDate(input: String?): LocalDate? {
    try {
        val formatter = DateTimeFormatter.ofPattern("d MMM yyyy", Locale.ENGLISH)
        return LocalDate.parse(input!!.trim(), formatter)
    } catch (e: Exception) {
        return null
    }
}

private fun parseTime(input: String?): LocalTime? {
    try {
        val formatter = DateTimeFormatter.ofPattern("HH:mm")
        return LocalTime.parse(input!!.trim(), formatter)
    } catch (e: Exception) {
        return null
    }
}
