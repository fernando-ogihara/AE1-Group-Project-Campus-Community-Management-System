package data

import model.Reservation
import model.ReservationStatus

// the 14 starting reservations from the brief, dont change them
fun getSeedReservations(): MutableList<Reservation> {
    val list = mutableListOf<Reservation>()

    list.add(Reservation("R001", "S001", "E001", ReservationStatus.ACTIVE))
    list.add(Reservation("R002", "S002", "E001", ReservationStatus.ACTIVE))
    list.add(Reservation("R003", "S003", "E001", ReservationStatus.USER_CANCELLED))
    list.add(Reservation("R004", "S001", "E002", ReservationStatus.ACTIVE))
    list.add(Reservation("R005", "S002", "E002", ReservationStatus.ACTIVE))
    list.add(Reservation("R006", "S004", "E002", ReservationStatus.ACTIVE))
    list.add(Reservation("R007", "S005", "E002", ReservationStatus.ACTIVE))
    list.add(Reservation("R008", "S006", "E003", ReservationStatus.ACTIVE))
    list.add(Reservation("R009", "S001", "E004", ReservationStatus.COMPLETED))
    list.add(Reservation("R010", "S003", "E004", ReservationStatus.COMPLETED))
    list.add(Reservation("R011", "S004", "E005", ReservationStatus.COMPLETED))
    list.add(Reservation("R012", "S005", "E005", ReservationStatus.USER_CANCELLED))
    list.add(Reservation("R013", "S002", "E006", ReservationStatus.EVENT_CANCELLED))
    list.add(Reservation("R014", "S006", "E006", ReservationStatus.EVENT_CANCELLED))

    return list
}
