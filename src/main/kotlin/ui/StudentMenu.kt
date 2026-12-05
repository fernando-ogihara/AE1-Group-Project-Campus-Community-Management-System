package ui

import data.CampusData
import model.Student

class StudentMenu {
    // the student who is logged in
    var student: Student? = null

    fun show() {
        println()
        print("Type your student id (e.g., S001): ")
        val input = readlnOrNull()

        if (input == null) {
            return
        }

        student = findStudent(input.trim().uppercase())

        if (student == null) {
            println("Student not found, going back")
            return
        }

        println("Hello " + student!!.name)
        runMenu()
    }

    private fun findStudent(id: String): Student? {
        for (item in CampusData.students) {
            if (item.id == id) {
                return item
            }
        }
        return null
    }

    private fun runMenu() {
        var running = true

        while (running) {
            println()
            println("##### Student Menu #####")
            println("1. View and search events")
            println("2. Make a reservation")
            println("3. My reservations")
            println("0. Back")
            print("Please select an option: ")

            val input = readlnOrNull()

            if (input == null || input == "0") {
                running = false
            } else if (input == "1") {
                println("Not done yet...")
            } else if (input == "2") {
                println("Not done yet...")
            } else if (input == "3") {
                println("Not done yet...")
            } else {
                println("Invalid option. Please try again")
            }
        }
    }
}
