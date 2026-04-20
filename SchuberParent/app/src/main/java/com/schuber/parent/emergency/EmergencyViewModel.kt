package com.schuber.parent.emergency

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.schuber.parent.common.Constants
import com.schuber.parent.models.SOSAlert
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

data class EmergencyUpdate(
    val id: String,
    val message: String,
    val timestamp: Long = System.currentTimeMillis(),
    val type: String = "INFO"  // INFO, SUCCESS, WARNING
)

class EmergencyViewModel : ViewModel() {

    private val _sosAlert = MutableLiveData<SOSAlert>()
    val sosAlert: LiveData<SOSAlert> = _sosAlert

    private val _updates = MutableLiveData<List<EmergencyUpdate>>()
    val updates: LiveData<List<EmergencyUpdate>> = _updates

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _alertSent = MutableLiveData<Boolean>()
    val alertSent: LiveData<Boolean> = _alertSent

    private val updatesList = mutableListOf<EmergencyUpdate>()

    fun sendSOSAlert(alertType: String, childId: String, message: String, lat: Double, lng: Double) {
        _isLoading.value = true
        viewModelScope.launch {
            delay(Constants.MOCK_DELAY_MS)
            val alert = SOSAlert(
                id = "sos_${System.currentTimeMillis()}",
                parentId = "parent_001",
                childId = childId,
                alertType = alertType,
                message = message,
                lat = lat,
                lng = lng
            )
            _sosAlert.value = alert
            _isLoading.value = false
            _alertSent.value = true
            simulateResponseUpdates()
        }
    }

    private fun simulateResponseUpdates() {
        val responseTimeline = listOf(
            Pair(1000L, EmergencyUpdate("u1", "🚨 SOS alert sent to dispatch center", type = "WARNING")),
            Pair(2500L, EmergencyUpdate("u2", "✅ Driver Rajesh Kumar notified", type = "SUCCESS")),
            Pair(4500L, EmergencyUpdate("u3", "✅ School admin has been alerted", type = "SUCCESS")),
            Pair(7000L, EmergencyUpdate("u4", "🚑 Emergency services contacted", type = "WARNING")),
            Pair(10000L, EmergencyUpdate("u5", "👮 Nearest support team dispatched", type = "INFO")),
            Pair(14000L, EmergencyUpdate("u6", "📞 Support team will call you shortly", type = "SUCCESS")),
        )

        viewModelScope.launch {
            responseTimeline.forEach { (delayMs, update) ->
                delay(delayMs)
                updatesList.add(update)
                _updates.postValue(updatesList.toList())
            }
        }
    }

    fun cancelSOS(alertId: String) {
        viewModelScope.launch {
            delay(Constants.MOCK_DELAY_MS)
            updatesList.add(EmergencyUpdate("u_cancel", "❌ SOS cancelled by parent", type = "INFO"))
            _updates.postValue(updatesList.toList())
            _sosAlert.value = _sosAlert.value?.copy(status = "RESOLVED")
        }
    }
}
