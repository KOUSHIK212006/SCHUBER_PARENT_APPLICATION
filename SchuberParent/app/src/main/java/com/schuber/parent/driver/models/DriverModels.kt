package com.schuber.parent.driver.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Driver(
    val id: String = "",
    val name: String = "",
    val phone: String = "",
    val photoUrl: String? = null,
    val rating: Float = 4.5f,
    val totalTrips: Int = 0,
    val experience: String = "",
    val licenseNumber: String = "",
    val isVerified: Boolean = true,
    val currentLat: Double = 0.0,
    val currentLng: Double = 0.0,
    val vehicleId: String = ""
) : Parcelable

@Parcelize
data class Vehicle(
    val id: String = "",
    val numberPlate: String = "",
    val type: String = "VAN",   // VAN, BUS, MINI_BUS
    val capacity: Int = 12,
    val model: String = "",
    val color: String = "",
    val insuranceExpiry: String = "",
    val rcExpiry: String = "",
    val photoUrl: String? = null
) : Parcelable

fun mockDriver() = Driver(
    id = "d001",
    name = "Rajesh Kumar",
    phone = "+91 98765 43210",
    rating = 4.7f,
    totalTrips = 1245,
    experience = "5 years",
    licenseNumber = "KA0120191234",
    isVerified = true,
    currentLat = 12.9352,
    currentLng = 77.6245,
    vehicleId = "v001"
)

fun mockVehicle() = Vehicle(
    id = "v001",
    numberPlate = "KA 01 AB 1234",
    type = "VAN",
    capacity = 12,
    model = "Tata Winger",
    color = "White",
    insuranceExpiry = "Dec 2025",
    rcExpiry = "Jan 2027"
)
