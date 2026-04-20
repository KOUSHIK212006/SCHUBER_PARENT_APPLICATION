package com.schuber.parent.payments

import androidx.activity.viewModels
import com.schuber.parent.R
import com.schuber.parent.common.BaseActivity
import com.schuber.parent.common.extensions.hide
import com.schuber.parent.common.extensions.show
import com.schuber.parent.common.extensions.toast
import com.schuber.parent.databinding.ActivityPaymentHistoryBinding
import com.schuber.parent.payments.adapters.BillingHistoryAdapter

class PaymentHistoryActivity : BaseActivity() {

    private lateinit var binding: ActivityPaymentHistoryBinding
    private val viewModel: PaymentsViewModel by viewModels()
    private lateinit var adapter: BillingHistoryAdapter

    override fun getLayoutResId() = R.layout.activity_payment_history

    override fun initViews() {
        binding = ActivityPaymentHistoryBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        binding.toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }

        adapter = BillingHistoryAdapter { transaction ->
            toast("Invoice ${transaction.invoiceId} download started")
        }
        binding.rvBillingHistory.adapter = adapter
    }

    override fun setupObservers() {
        viewModel.transactions.observe(this) { transactions ->
            adapter.submitList(transactions)
            val total = transactions.filter { it.status == "SUCCESS" }.sumOf { it.amount }
            binding.tvTotalSpent.text = "Total Paid: $${String.format("%.2f", total)}"
        }
        viewModel.isLoading.observe(this) { loading ->
            if (loading) binding.progressBar.show() else binding.progressBar.hide()
        }
    }

    override fun setupListeners() {}
}
