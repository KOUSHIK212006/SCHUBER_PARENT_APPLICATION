package com.schuber.parent.attendance.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

enum class AttendanceEventType {
    BOARDED, IN_TRANSIT, ARRIVED_SCHOOL, DEPARTED_SCHOOL, DROPPED, ABSENT, LATE
}

@Parcelize
data class AttendanceRecord(
    val id: String = "",
    val childId: String = "",
    val date: String = "",          // "2024-01-15"
    val displayDate: String = "",   // "Monday, 15 Jan"
    val events: List<AttendanceEvent> = emptyList(),
    val overallStatus: String = "COMPLETE" // COMPLETE, PARTIAL, ABSENT
) : Parcelable

@Parcelize
data class AttendanceEvent(
    val id: String = "",
    val type: AttendanceEventType = AttendanceEventType.IN_TRANSIT,
    val time: String = "",          // "07:45 AM"
    val location: String = "",
    val notes: String = "",
    val driverName: String = "",
    val vehicleNumber: String = ""
) : Parcelable

fun mockAttendanceRecords() = listOf(
    AttendanceRecord(
        id = "r1", childId = "s1", date = "2024-01-15", displayDate = "Today, 15 Jan",
        events = listOf(
            AttendanceEvent("e1", AttendanceEventType.BOARDED, "07:45 AM", "Home - 12th Main, Koramangala", "Boarded van", "Rajesh Kumar", "KA 01 AB 1234"),
            AttendanceEvent("e2", AttendanceEventType.IN_TRANSIT, "08:00 AM", "Koramangala 5th Block", "En route to school"),
            AttendanceEvent("e3", AttendanceEventType.ARRIVED_SCHOOL, "08:32 AM", "Delhi Public School, Whitefield", "Arrived at school", "Rajesh Kumar", "KA 01 AB 1234"),
            AttendanceEvent("e4", AttendanceEventType.DEPARTED_SCHOOL, "03:15 PM", "Delhi Public School", "Left school"),
            AttendanceEvent("e5", AttendanceEventType.DROPPED, "03:58 PM", "Home - 12th Main, Koramangala", "Dropped safely", "Rajesh Kumar", "KA 01 AB 1234"),
        ),
        overallStatus = "COMPLETE"
    ),
    AttendanceRecord(
        id = "r2", childId = "s1", date = "2024-01-14", displayDate = "Yesterday, 14 Jan",
        events = listOf(
            AttendanceEvent("e6", AttendanceEventType.BOARDED, "07:50 AM", "Home", "Boarded (5 min late)"),
            AttendanceEvent("e7", AttendanceEventType.ARRIVED_SCHOOL, "08:40 AM", "Delhi Public School", "Arrived (delay due to traffic)"),
            AttendanceEvent("e8", AttendanceEventType.DROPPED, "04:05 PM", "Home", "Dropped safely"),
        ),
        overallStatus = "COMPLETE"
    ),
    AttendanceRecord(
        id = "r3", childId = "s1", date = "2024-01-13", displayDate = "Saturday, 13 Jan",
        events = emptyList(),
        overallStatus = "ABSENT"
    ),
)
