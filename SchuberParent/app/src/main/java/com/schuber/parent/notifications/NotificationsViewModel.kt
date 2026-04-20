package com.schuber.parent.notifications

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.schuber.parent.common.Constants
import com.schuber.parent.notifications.models.NotificationItem
import com.schuber.parent.notifications.models.NotificationType
import com.schuber.parent.notifications.models.mockNotifications
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

enum class NotifFilter { ALL, TODAY, WEEK }

class NotificationsViewModel : ViewModel() {

    private val _notifications = MutableLiveData<List<NotificationItem>>()
    val notifications: LiveData<List<NotificationItem>> = _notifications

    private val _unreadCount = MutableLiveData<Int>()
    val unreadCount: LiveData<Int> = _unreadCount

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private var allNotifications = mutableListOf<NotificationItem>()
    private var currentFilter = NotifFilter.ALL

    init { loadNotifications() }

    fun loadNotifications() {
        _isLoading.value = true
        viewModelScope.launch {
            delay(Constants.MOCK_DELAY_MS)
            allNotifications = mockNotifications().toMutableList()
            applyFilter(currentFilter)
            _unreadCount.value = allNotifications.count { !it.isRead }
            _isLoading.value = false
        }
    }

    fun setFilter(filter: NotifFilter) {
        currentFilter = filter
        applyFilter(filter)
    }

    private fun applyFilter(filter: NotifFilter) {
        val now = System.currentTimeMillis()
        val filtered = when (filter) {
            NotifFilter.ALL   -> allNotifications
            NotifFilter.TODAY -> allNotifications.filter { now - it.timestamp < 86_400_000 }
            NotifFilter.WEEK  -> allNotifications.filter { now - it.timestamp < 604_800_000 }
        }
        _notifications.value = filtered
    }

    fun markAsRead(notificationId: String) {
        val idx = allNotifications.indexOfFirst { it.id == notificationId }
        if (idx >= 0) {
            allNotifications[idx] = allNotifications[idx].copy(isRead = true)
            applyFilter(currentFilter)
            _unreadCount.value = allNotifications.count { !it.isRead }
        }
    }

    fun markAllAsRead() {
        allNotifications = allNotifications.map { it.copy(isRead = true) }.toMutableList()
        applyFilter(currentFilter)
        _unreadCount.value = 0
    }
}
