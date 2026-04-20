package com.schuber.parent.tracking

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.schuber.parent.common.Constants
import com.schuber.parent.dashboard.VanStatus
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch

class TrackingViewModel : ViewModel() {

    private val _vanStatus = MutableLiveData<VanStatus>()
    val vanStatus: LiveData<VanStatus> = _vanStatus

    private val _etaText = MutableLiveData<String>()
    val etaText: LiveData<String> = _etaText

    private val _speedText = MutableLiveData<String>()
    val speedText: LiveData<String> = _speedText

    private var trackingJob: Job? = null
    private val mockPath = listOf(
        Pair(12.9352, 77.6245), Pair(12.9365, 77.6278), Pair(12.9380, 77.6310),
        Pair(12.9400, 77.6360), Pair(12.9430, 77.6430), Pair(12.9470, 77.6530),
        Pair(12.9530, 77.6700), Pair(12.9600, 77.6900), Pair(12.9660, 77.7150),
        Pair(12.9700, 77.7380), Pair(12.9716, 77.7499)
    )
    private var pathIndex = 0

    fun startTracking() {
        trackingJob?.cancel()
        _vanStatus.value = VanStatus(lat = mockPath[0].first, lng = mockPath[0].second, etaMinutes = 10)
        trackingJob = viewModelScope.launch {
            while (isActive) {
                delay(Constants.LOCATION_UPDATE_INTERVAL)
                if (pathIndex < mockPath.size - 1) pathIndex++
                val (lat, lng) = mockPath[pathIndex]
                val eta = maxOf(0, 10 - pathIndex)
                val speed = (25..55).random().toFloat()
                _vanStatus.postValue(VanStatus(
                    status = if (pathIndex >= mockPath.size - 1) "ARRIVED" else "ON_THE_WAY",
                    displayText = if (eta > 0) "En route to school" else "Arrived",
                    etaMinutes = eta, lat = lat, lng = lng, speed = speed
                ))
                _etaText.postValue(if (eta > 0) "ETA: $eta min" else "Arrived at school")
                _speedText.postValue("${speed.toInt()} km/h")
            }
        }
    }

    fun stopTracking() { trackingJob?.cancel() }

    override fun onCleared() { super.onCleared(); trackingJob?.cancel() }
}
