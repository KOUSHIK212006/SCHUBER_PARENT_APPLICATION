package com.schuber.parent.payments.adapters

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.schuber.parent.databinding.ItemBillingHistoryBinding
import com.schuber.parent.payments.models.Transaction
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class BillingHistoryAdapter(
    private val onDownloadInvoice: (Transaction) -> Unit
) : ListAdapter<Transaction, BillingHistoryAdapter.VH>(DIFF) {

    override fun onCreateViewHolder(p: ViewGroup, v: Int) = VH(
        ItemBillingHistoryBinding.inflate(LayoutInflater.from(p.context), p, false)
    )
    override fun onBindViewHolder(h: VH, pos: Int) = h.bind(getItem(pos))

    inner class VH(private val b: ItemBillingHistoryBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(t: Transaction) {
            b.tvPlanName.text = t.planName
            b.tvAmount.text = "${t.currency} ${String.format("%.2f", t.amount)}"
            b.tvDate.text = SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date(t.date))
            b.tvInvoiceId.text = t.invoiceId
            b.tvPaymentMethod.text = t.paymentMethod
            val (statusText, color) = when (t.status) {
                "SUCCESS"  -> Pair("Paid", "#4CAF50")
                "FAILED"   -> Pair("Failed", "#FF5252")
                "PENDING"  -> Pair("Pending", "#FF9800")
                "REFUNDED" -> Pair("Refunded", "#2196F3")
                else       -> Pair(t.status, "#B0B0B0")
            }
            b.tvStatus.text = statusText
            b.tvStatus.setTextColor(Color.parseColor(color))
            b.chipStatus.text = statusText
            b.chipStatus.setChipBackgroundColorResource(android.R.color.transparent)
            b.btnDownload.setOnClickListener { onDownloadInvoice(t) }
        }
    }

    companion object {
        val DIFF = object : DiffUtil.ItemCallback<Transaction>() {
            override fun areItemsTheSame(o: Transaction, n: Transaction) = o.id == n.id
            override fun areContentsTheSame(o: Transaction, n: Transaction) = o == n
        }
    }
}
