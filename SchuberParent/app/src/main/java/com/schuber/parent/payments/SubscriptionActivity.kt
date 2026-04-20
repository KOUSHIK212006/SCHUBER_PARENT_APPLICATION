package com.schuber.parent.payments

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.activity.viewModels
import androidx.recyclerview.widget.RecyclerView
import com.schuber.parent.R
import com.schuber.parent.common.BaseActivity
import com.schuber.parent.common.extensions.hide
import com.schuber.parent.common.extensions.show
import com.schuber.parent.common.extensions.toast
import com.schuber.parent.databinding.ActivitySubscriptionBinding
import com.schuber.parent.databinding.ItemPlanCardBinding
import com.schuber.parent.payments.models.Plan

class SubscriptionActivity : BaseActivity() {

    private lateinit var binding: ActivitySubscriptionBinding
    private val viewModel: PaymentsViewModel by viewModels()

    override fun getLayoutResId() = R.layout.activity_subscription

    override fun initViews() {
        binding = ActivitySubscriptionBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        binding.toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }
    }

    override fun setupObservers() {
        viewModel.subscriptionStatus.observe(this) { status ->
            binding.tvCurrentPlan.text = status.planName
            binding.tvExpiry.text = "Expires: ${status.expiresOn}"
            binding.tvDaysLeft.text = "${status.daysLeft} days left"
            binding.tvStatusBadge.text = if (status.isActive) "ACTIVE" else "EXPIRED"
            binding.tvStatusBadge.setTextColor(
                if (status.isActive) Color.parseColor("#4CAF50") else Color.parseColor("#FF5252")
            )
        }
        viewModel.plans.observe(this) { plans ->
            setupPlanCards(plans)
        }
        viewModel.isLoading.observe(this) { loading ->
            if (loading) binding.progressBar.show() else binding.progressBar.hide()
        }
        viewModel.paymentSuccess.observe(this) { success ->
            if (success) {
                toast("Payment successful! Subscription activated.")
            }
        }
    }

    override fun setupListeners() {
        binding.btnViewHistory.setOnClickListener {
            startActivity(Intent(this, PaymentHistoryActivity::class.java))
        }
    }

    private fun setupPlanCards(plans: List<Plan>) {
        // Inline simple plan adapter
        val adapter = object : RecyclerView.Adapter<RecyclerView.ViewHolder>() {
            override fun getItemCount() = plans.size
            override fun onCreateViewHolder(parent: ViewGroup, vt: Int) =
                object : RecyclerView.ViewHolder(
                    ItemPlanCardBinding.inflate(LayoutInflater.from(parent.context), parent, false).root
                ) {}
            override fun onBindViewHolder(holder: RecyclerView.ViewHolder, pos: Int) {
                val plan = plans[pos]
                val b = ItemPlanCardBinding.bind(holder.itemView)
                b.tvPlanName.text = plan.name
                b.tvPrice.text = if (plan.price == 0.0) "Free"
                    else "$${String.format("%.2f", plan.price)}"
                b.tvCycle.text = "/${plan.billingCycle.lowercase()}"
                b.tvFeatures.text = plan.features.joinToString("\n") { "✓ $it" }
                b.chipPopular.visibility =
                    if (plan.isPopular) android.view.View.VISIBLE else android.view.View.GONE
                b.btnSelectPlan.setOnClickListener { viewModel.purchasePlan(plan) }
                b.btnSelectPlan.text = if (plan.price == 0.0) "Start Free Trial" else "Choose Plan"
            }
        }
        binding.rvPlans.adapter = adapter
    }
}
