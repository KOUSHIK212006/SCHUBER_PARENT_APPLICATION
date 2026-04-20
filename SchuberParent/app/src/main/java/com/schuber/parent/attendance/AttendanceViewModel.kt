package com.schuber.parent.attendance

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.schuber.parent.attendance.models.AttendanceRecord
import com.schuber.parent.attendance.models.mockAttendanceRecords
import com.schuber.parent.common.Constants
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class AttendanceViewModel : ViewModel() {
    private val _records = MutableLiveData<List<AttendanceRecord>>()
    val records: LiveData<List<AttendanceRecord>> = _records

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    init { loadRecords() }

    fun loadRecords() {
        _isLoading.value = true
        viewModelScope.launch {
            delay(Constants.MOCK_DELAY_MS)
            _records.value = mockAttendanceRecords()
            _isLoading.value = false
        }
    }
}
