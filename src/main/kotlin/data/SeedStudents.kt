package data

import model.Student

// the 6 starting students from the brief, dont change them
fun getSeedStudents(): MutableList<Student> {
    val list = mutableListOf<Student>()

    list.add(Student("S001", "Aisha Khan", "Computing", "aisha.khan@student.ac.uk", "aisha", "Student123"))
    list.add(Student("S002", "Daniel Green", "Business Management", "daniel.green@student.ac.uk", "daniel", "Student123"))
    list.add(Student("S003", "Maya Patel", "Cyber Security", "maya.patel@student.ac.uk", "maya", "Student123"))
    list.add(Student("S004", "Omar Hassan", "Software Engineering", "omar.hassan@student.ac.uk", "omar", "Student123"))
    list.add(Student("S005", "Emily Carter", "Psychology", "emily.carter@student.ac.uk", "emily", "Student123"))
    list.add(Student("S006", "Lucas Martin", "Digital Marketing", "lucas.martin@student.ac.uk", "lucas", "Student123"))

    return list
}
