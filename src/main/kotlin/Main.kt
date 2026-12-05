import ui.AdminMenu
import ui.StudentMenu

fun main() {
    var running = true

    while (running) {
        println()
        println("****** Campus Community System ******")
        println("1. Student")
        println("2. Administrator")
        println("0. Exit")
        print("Please select one: ")

        val input = readlnOrNull()

        if (input == "1") {
            StudentMenu().show()
        } else if (input == "2") {
            AdminMenu().show()
        } else if (input == "0") {
            println("Thanks for the participation!")
            running = false
        } else {
            println("Thats not an option, try again")
        }
    }
}
