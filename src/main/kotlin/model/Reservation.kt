package model

// one booking, get the ids 
// of the student and event
class Reservation(
    val id: String,
    val studentId: String,
    val eventId: String,
    var status: ReservationStatus
)
