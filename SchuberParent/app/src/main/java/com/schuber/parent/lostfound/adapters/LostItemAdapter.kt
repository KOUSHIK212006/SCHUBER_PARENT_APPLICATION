package com.schuber.parent.lostfound.adapters

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.schuber.parent.databinding.ItemLostItemBinding
import com.schuber.parent.lostfound.LostItem
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class LostItemAdapter(
    private val onItemClick: (LostItem) -> Unit
) : ListAdapter<LostItem, LostItemAdapter.VH>(DIFF) {

    override fun onCreateViewHolder(p: ViewGroup, v: Int) = VH(
        ItemLostItemBinding.inflate(LayoutInflater.from(p.context), p, false)
    )
    override fun onBindViewHolder(h: VH, pos: Int) = h.bind(getItem(pos))

    inner class VH(private val b: ItemLostItemBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(item: LostItem) {
            b.tvItemName.text = item.itemName
            b.tvDescription.text = item.description
            b.tvChildName.text = item.childName
            b.tvReportedDate.text = "Reported: ${formatDate(item.reportedDate)}"
            val (statusText, color, icon) = when (item.status) {
                "REPORTED" -> Triple("Reported", "#FF9800", "📋")
                "FOUND"    -> Triple("Found", "#4CAF50", "✅")
                "RETURNED" -> Triple("Returned", "#2196F3", "🎯")
                else       -> Triple("Unknown", "#B0B0B0", "❓")
            }
            b.tvStatus.text = "$icon $statusText"
            b.tvStatus.setTextColor(Color.parseColor(color))

            // Timeline dots
            b.stepReported.alpha  = 1f
            b.stepFound.alpha     = if (item.foundDate != null) 1f else 0.3f
            b.stepReturned.alpha  = if (item.returnedDate != null) 1f else 0.3f

            b.root.setOnClickListener { onItemClick(item) }
        }

        private fun formatDate(ts: Long) =
            SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault()).format(Date(ts))
    }

    companion object {
        val DIFF = object : DiffUtil.ItemCallback<LostItem>() {
            override fun areItemsTheSame(o: LostItem, n: LostItem) = o.id == n.id
            override fun areContentsTheSame(o: LostItem, n: LostItem) = o == n
        }
    }
}
