package com.schuber.parent.location

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.schuber.parent.common.Constants
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

data class LocationPoint(
    val lat: Double = 0.0,
    val lng: Double = 0.0,
    val address: String = "",
    val time: String = ""
)

class PickupDropViewModel : ViewModel() {

    private val _pickupLocation = MutableLiveData<LocationPoint>()
    val pickupLocation: LiveData<LocationPoint> = _pickupLocation

    private val _dropLocation = MutableLiveData<LocationPoint>()
    val dropLocation: LiveData<LocationPoint> = _dropLocation

    private val _saveSuccess = MutableLiveData<Boolean>()
    val saveSuccess: LiveData<Boolean> = _saveSuccess

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    init { loadSavedLocations() }

    private fun loadSavedLocations() {
        _pickupLocation.value = LocationPoint(12.9352, 77.6245, "12th Main, Koramangala, Bengaluru", "07:30 AM")
        _dropLocation.value = LocationPoint(12.9352, 77.6245, "12th Main, Koramangala, Bengaluru", "04:00 PM")
    }

    fun setPickupLocation(lat: Double, lng: Double, address: String) {
        _pickupLocation.value = (_pickupLocation.value ?: LocationPoint()).copy(lat = lat, lng = lng, address = address)
    }

    fun setDropLocation(lat: Double, lng: Double, address: String) {
        _dropLocation.value = (_dropLocation.value ?: LocationPoint()).copy(lat = lat, lng = lng, address = address)
    }

    fun setPickupTime(time: String) {
        _pickupLocation.value = _pickupLocation.value?.copy(time = time)
    }

    fun setDropTime(time: String) {
        _dropLocation.value = _dropLocation.value?.copy(time = time)
    }

    fun saveLocations() {
        _isLoading.value = true
        viewModelScope.launch {
            delay(Constants.MOCK_DELAY_MS)
            _isLoading.value = false
            _saveSuccess.value = true
        }
    }
}
