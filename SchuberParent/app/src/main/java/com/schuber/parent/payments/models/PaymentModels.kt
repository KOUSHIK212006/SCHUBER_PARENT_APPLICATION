package com.schuber.parent.payments.models

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Plan(
    val id: String,
    val name: String,
    val price: Double,
    val currency: String = "USD",
    val billingCycle: String,   // MONTHLY, YEARLY
    val features: List<String>,
    val isPopular: Boolean = false
) : Parcelable

@Parcelize
data class Transaction(
    val id: String,
    val planName: String,
    val amount: Double,
    val currency: String = "USD",
    val status: String,         // SUCCESS, FAILED, PENDING, REFUNDED
    val date: Long,
    val invoiceId: String,
    val paymentMethod: String
) : Parcelable

fun mockPlans() = listOf(
    Plan(
        id = "plan_trial",
        name = "Free Trial",
        price = 0.0,
        billingCycle = "14 DAYS",
        features = listOf("Real-time tracking", "Boarding alerts", "1 child profile", "Basic support"),
        isPopular = false
    ),
    Plan(
        id = "plan_monthly",
        name = "Monthly",
        price = 29.99,
        billingCycle = "MONTHLY",
        features = listOf("Real-time tracking", "All notifications", "3 child profiles", "SOS feature", "Priority support"),
        isPopular = false
    ),
    Plan(
        id = "plan_yearly",
        name = "Yearly",
        price = 299.99,
        billingCycle = "YEARLY",
        features = listOf("Everything in Monthly", "5 child profiles", "Attendance reports", "AI assistant", "Dedicated support", "Save 17%"),
        isPopular = true
    )
)

fun mockTransactions() = listOf(
    Transaction("t001","Yearly Plan",299.99,"USD","SUCCESS",System.currentTimeMillis()-2592000000,"INV-2024-001","Credit Card"),
    Transaction("t002","Monthly Plan",29.99,"USD","SUCCESS",System.currentTimeMillis()-5184000000,"INV-2024-002","UPI"),
    Transaction("t003","Monthly Plan",29.99,"USD","FAILED",System.currentTimeMillis()-7776000000,"INV-2024-003","Debit Card"),
)
