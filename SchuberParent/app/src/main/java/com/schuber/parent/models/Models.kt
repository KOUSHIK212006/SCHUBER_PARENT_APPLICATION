package com.schuber.parent.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class User(
    val id: String = "",
    val name: String = "",
    val email: String = "",
    val phone: String = "",
    val profilePhotoUrl: String? = null,
    val createdAt: Long = System.currentTimeMillis()
) : Parcelable

@Parcelize
data class Child(
    val id: String = "",
    val parentId: String = "",
    val name: String = "",
    val age: Int = 0,
    val school: String = "",
    val classSection: String = "",
    val profilePhotoUrl: String? = null,
    val routeId: String = "",
    val routeName: String = "",
    val isActive: Boolean = true,
    val driverId: String = ""
) : Parcelable

@Parcelize
data class Route(
    val id: String = "",
    val name: String = "",
    val pickupLat: Double = 0.0,
    val pickupLng: Double = 0.0,
    val pickupAddress: String = "",
    val dropLat: Double = 0.0,
    val dropLng: Double = 0.0,
    val dropAddress: String = "",
    val schoolLat: Double = 0.0,
    val schoolLng: Double = 0.0,
    val pickupTime: String = "",
    val dropTime: String = "",
    val stops: List<RouteStop> = emptyList()
) : Parcelable

@Parcelize
data class RouteStop(
    val id: String = "",
    val name: String = "",
    val lat: Double = 0.0,
    val lng: Double = 0.0,
    val order: Int = 0
) : Parcelable

@Parcelize
data class SOSAlert(
    val id: String = "",
    val parentId: String = "",
    val childId: String = "",
    val alertType: String = "GENERAL",  // GENERAL, MEDICAL, ACCIDENT, DELAY
    val status: String = "ACTIVE",      // ACTIVE, ACKNOWLEDGED, RESOLVED
    val message: String = "",
    val lat: Double = 0.0,
    val lng: Double = 0.0,
    val createdAt: Long = System.currentTimeMillis(),
    val resolvedAt: Long? = null
) : Parcelable
