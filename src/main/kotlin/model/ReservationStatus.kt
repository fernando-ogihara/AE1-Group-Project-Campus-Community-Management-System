package model

enum class ReservationStatus {
    ACTIVE,
    COMPLETED,
    USER_CANCELLED,
    EVENT_CANCELLED;

    // text displayed to the user
    fun getText(): String {
        if (this == ACTIVE) {
            return "Active"
        }
        if (this == COMPLETED) {
            return "Completed"
        }
        if (this == USER_CANCELLED) {
            return "User Cancelled"
        }
        return "Event Cancelled"
    }
}
