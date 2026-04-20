package com.schuber.parent.student

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.schuber.parent.common.Constants
import com.schuber.parent.student.models.Student
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class StudentViewModel : ViewModel() {

    private val _students = MutableLiveData<List<Student>>()
    val students: LiveData<List<Student>> = _students

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _saveSuccess = MutableLiveData<Boolean>()
    val saveSuccess: LiveData<Boolean> = _saveSuccess

    private val _deleteSuccess = MutableLiveData<Boolean>()
    val deleteSuccess: LiveData<Boolean> = _deleteSuccess

    init { loadStudents() }

    fun loadStudents() {
        _isLoading.value = true
        viewModelScope.launch {
            delay(Constants.MOCK_DELAY_MS)
            _students.value = mockStudents()
            _isLoading.value = false
        }
    }

    fun saveStudent(student: Student) {
        _isLoading.value = true
        viewModelScope.launch {
            delay(Constants.MOCK_DELAY_MS)
            val current = _students.value?.toMutableList() ?: mutableListOf()
            val idx = current.indexOfFirst { it.id == student.id }
            if (idx >= 0) current[idx] = student else current.add(student.copy(id = "s${System.currentTimeMillis()}"))
            _students.value = current
            _isLoading.value = false
            _saveSuccess.value = true
        }
    }

    fun deleteStudent(studentId: String) {
        _isLoading.value = true
        viewModelScope.launch {
            delay(Constants.MOCK_DELAY_MS)
            _students.value = _students.value?.filter { it.id != studentId }
            _isLoading.value = false
            _deleteSuccess.value = true
        }
    }

    fun toggleStudentActive(studentId: String) {
        val current = _students.value?.toMutableList() ?: return
        val idx = current.indexOfFirst { it.id == studentId }
        if (idx >= 0) {
            current[idx] = current[idx].copy(isActive = !current[idx].isActive)
            _students.value = current
        }
    }

    private fun mockStudents() = listOf(
        Student("s001","p001","Arjun Sharma",8,"Delhi Public School, Whitefield","Class 3 - Section A",null,"r007",isActive=true,driverName="Rajesh Kumar",vehicleNumber="KA 01 AB 1234"),
        Student("s002","p001","Priya Sharma",11,"Delhi Public School, Whitefield","Class 6 - Section B",null,"r007",isActive=true,driverName="Rajesh Kumar",vehicleNumber="KA 01 AB 1234"),
    )
}
