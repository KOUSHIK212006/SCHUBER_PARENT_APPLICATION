package com.schuber.parent.medical

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.schuber.parent.common.Constants
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class MedicalViewModel : ViewModel() {
    private val _alertSent = MutableLiveData<Boolean>()
    val alertSent: LiveData<Boolean> = _alertSent

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    fun sendMedicalAlert(childName: String, symptoms: String, location: String) {
        _isLoading.value = true
        viewModelScope.launch {
            delay(Constants.MOCK_DELAY_MS)
            _isLoading.value = false
            _alertSent.value = true
        }
    }
}
