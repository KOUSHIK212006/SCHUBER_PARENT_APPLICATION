package com.schuber.parent.dashboard

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.schuber.parent.common.Constants
import com.schuber.parent.driver.models.Driver
import com.schuber.parent.driver.models.mockDriver
import com.schuber.parent.driver.models.mockVehicle
import com.schuber.parent.driver.models.Vehicle
import com.schuber.parent.notifications.models.NotificationItem
import com.schuber.parent.notifications.models.NotificationType
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

data class VanStatus(
    val status: String = "ON_THE_WAY",      // ON_THE_WAY, CHILD_BOARDED, ARRIVED_SCHOOL, RETURNING, CHILD_DROPPED
    val displayText: String = "Van on the way",
    val etaMinutes: Int = 8,
    val lat: Double = 12.9352,
    val lng: Double = 77.6245,
    val speed: Float = 35f,
    val lastUpdated: Long = System.currentTimeMillis()
)

class HomeDashboardViewModel : ViewModel() {

    private val _vanStatus = MutableLiveData<VanStatus>()
    val vanStatus: LiveData<VanStatus> = _vanStatus

    private val _driver = MutableLiveData<Driver>()
    val driver: LiveData<Driver> = _driver

    private val _vehicle = MutableLiveData<Vehicle>()
    val vehicle: LiveData<Vehicle> = _vehicle

    private val _quickAlerts = MutableLiveData<List<NotificationItem>>()
    val quickAlerts: LiveData<List<NotificationItem>> = _quickAlerts

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private var liveTrackingJob: Job? = null

    // Simulated van path for mock movement
    private val mockPath = listOf(
        Pair(12.9352, 77.6245),
        Pair(12.9358, 77.6260),
        Pair(12.9365, 77.6278),
        Pair(12.9372, 77.6295),
        Pair(12.9380, 77.6310),
        Pair(12.9388, 77.6325),
        Pair(12.9395, 77.6340),
        Pair(12.9402, 77.6355),
    )
    private var pathIndex = 0

    init {
        loadInitialData()
        startLiveTracking()
    }

    private fun loadInitialData() {
        _isLoading.value = true
        viewModelScope.launch {
            delay(Constants.MOCK_DELAY_MS)
            _driver.value = mockDriver()
            _vehicle.value = mockVehicle()
            _vanStatus.value = VanStatus(
                status = "ON_THE_WAY",
                displayText = "Van on the way",
                etaMinutes = 8,
                lat = mockPath[0].first,
                lng = mockPath[0].second
            )
            _quickAlerts.value = listOf(
                NotificationItem("a1", "Van Delayed", "10 min delay due to traffic on ORR", NotificationType.DELAY, false, System.currentTimeMillis() - 300000, childName = "Arjun"),
                NotificationItem("a2", "Child Boarded", "Arjun boarded the van at 7:45 AM", NotificationType.BOARDING, true, System.currentTimeMillis() - 1800000, childName = "Arjun"),
                NotificationItem("a3", "Route Update", "Slight route change due to road work", NotificationType.GENERAL, true, System.currentTimeMillis() - 3600000, childName = "Arjun"),
            )
            _isLoading.value = false
        }
    }

    fun startLiveTracking() {
        liveTrackingJob?.cancel()
        liveTrackingJob = viewModelScope.launch {
            while (isActive) {
                delay(Constants.LOCATION_UPDATE_INTERVAL)
                simulateVanMovement()
            }
        }
    }

    fun stopLiveTracking() {
        liveTrackingJob?.cancel()
    }

    private fun simulateVanMovement() {
        if (pathIndex < mockPath.size - 1) pathIndex++
        val (lat, lng) = mockPath[pathIndex]
        val currentEta = maxOf(0, 8 - pathIndex)
        val statusText = when {
            pathIndex < 3 -> "Van on the way"
            pathIndex < 6 -> "Almost there"
            else -> "Arriving now"
        }
        _vanStatus.postValue(
            VanStatus(
                status = if (pathIndex >= mockPath.size - 1) "ARRIVING" else "ON_THE_WAY",
                displayText = statusText,
                etaMinutes = currentEta,
                lat = lat,
                lng = lng,
                speed = (25..45).random().toFloat(),
                lastUpdated = System.currentTimeMillis()
            )
        )
    }

    fun refreshData() {
        pathIndex = 0
        loadInitialData()
    }

    override fun onCleared() {
        super.onCleared()
        liveTrackingJob?.cancel()
    }
}
