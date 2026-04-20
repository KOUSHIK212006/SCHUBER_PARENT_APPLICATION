package com.schuber.parent.student.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Student(
    val id: String = "",
    val parentId: String = "",
    val name: String = "",
    val age: Int = 0,
    val school: String = "",
    val classSection: String = "",
    val profilePhotoUrl: String? = null,
    val routeId: String = "",
    val routeName: String = Constants.MOCK_ROUTE_NAME,
    val driverId: String = "",
    val driverName: String = Constants.MOCK_DRIVER_NAME,
    val vehicleNumber: String = Constants.MOCK_VEHICLE_NUMBER,
    val isActive: Boolean = true,
    val pickupAddress: String = "",
    val dropAddress: String = ""
) : Parcelable {
    companion object {
        const val MOCK_ROUTE_NAME = "Route 7 - Koramangala to DPS"
        const val MOCK_DRIVER_NAME = "Rajesh Kumar"
        const val MOCK_VEHICLE_NUMBER = "KA 01 AB 1234"
    }
}
