package com.schuber.parent.payments

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.schuber.parent.common.Constants
import com.schuber.parent.payments.models.Plan
import com.schuber.parent.payments.models.Transaction
import com.schuber.parent.payments.models.mockPlans
import com.schuber.parent.payments.models.mockTransactions
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

data class SubscriptionStatus(
    val isActive: Boolean = true,
    val planName: String = "Yearly Plan",
    val expiresOn: String = "Dec 31, 2025",
    val daysLeft: Int = 180
)

class PaymentsViewModel : ViewModel() {

    private val _plans = MutableLiveData<List<Plan>>()
    val plans: LiveData<List<Plan>> = _plans

    private val _transactions = MutableLiveData<List<Transaction>>()
    val transactions: LiveData<List<Transaction>> = _transactions

    private val _subscriptionStatus = MutableLiveData<SubscriptionStatus>()
    val subscriptionStatus: LiveData<SubscriptionStatus> = _subscriptionStatus

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _paymentSuccess = MutableLiveData<Boolean>()
    val paymentSuccess: LiveData<Boolean> = _paymentSuccess

    init {
        loadPlans()
        loadTransactions()
        loadSubscriptionStatus()
    }

    private fun loadPlans() {
        viewModelScope.launch {
            delay(Constants.MOCK_DELAY_MS)
            _plans.value = mockPlans()
        }
    }

    private fun loadTransactions() {
        viewModelScope.launch {
            delay(Constants.MOCK_DELAY_MS)
            _transactions.value = mockTransactions()
        }
    }

    private fun loadSubscriptionStatus() {
        _subscriptionStatus.value = SubscriptionStatus()
    }

    fun purchasePlan(plan: Plan) {
        _isLoading.value = true
        viewModelScope.launch {
            delay(1500L) // Simulate payment gateway
            _isLoading.value = false
            _paymentSuccess.value = true
            _subscriptionStatus.value = SubscriptionStatus(
                isActive = true,
                planName = plan.name,
                expiresOn = "Jan 31, 2026",
                daysLeft = if (plan.billingCycle == "YEARLY") 365 else 30
            )
        }
    }
}
