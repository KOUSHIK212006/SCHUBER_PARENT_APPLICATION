package com.schuber.parent.notifications.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class NotificationItem(
    val id: String = "",
    val title: String = "",
    val body: String = "",
    val type: NotificationType = NotificationType.GENERAL,
    val isRead: Boolean = false,
    val timestamp: Long = System.currentTimeMillis(),
    val childId: String = "",
    val childName: String = "",
    val extra: String? = null
) : Parcelable

enum class NotificationType {
    BOARDING, DROP, DELAY, EMERGENCY, SOS, GENERAL, PAYMENT, LOST_FOUND
}

fun mockNotifications() = listOf(
    NotificationItem("n1","Child Boarded","Arjun has boarded the van at 7:45 AM", NotificationType.BOARDING, false, System.currentTimeMillis() - 1800000, "s1", "Arjun"),
    NotificationItem("n2","Van Delayed","Today's van is running 10 minutes late due to traffic.", NotificationType.DELAY, false, System.currentTimeMillis() - 3600000, "s1", "Arjun"),
    NotificationItem("n3","Child Dropped","Arjun has been safely dropped at school at 8:30 AM", NotificationType.DROP, true, System.currentTimeMillis() - 86400000, "s1", "Arjun"),
    NotificationItem("n4","Route Change","Arjun's route has been updated. New stop added.", NotificationType.GENERAL, true, System.currentTimeMillis() - 172800000, "s1", "Arjun"),
    NotificationItem("n5","Payment Due","Your subscription renews on Jan 31. ₹2,999/year.", NotificationType.PAYMENT, true, System.currentTimeMillis() - 259200000, "s1", "Arjun"),
)
