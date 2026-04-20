package com.schuber.parent.dashboard.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.schuber.parent.R
import com.schuber.parent.databinding.ItemNotificationBinding
import com.schuber.parent.notifications.models.NotificationItem
import com.schuber.parent.notifications.models.NotificationType
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class QuickAlertAdapter(
    private val onItemClick: (NotificationItem) -> Unit
) : ListAdapter<NotificationItem, QuickAlertAdapter.ViewHolder>(DIFF_CALLBACK) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) = ViewHolder(
        ItemNotificationBinding.inflate(LayoutInflater.from(parent.context), parent, false)
    )

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class ViewHolder(private val b: ItemNotificationBinding) :
        RecyclerView.ViewHolder(b.root) {

        fun bind(item: NotificationItem) {
            b.tvTitle.text = item.title
            b.tvBody.text = item.body
            b.tvTime.text = formatTime(item.timestamp)
            b.ivIcon.setImageResource(iconFor(item.type))
            b.indicatorUnread.visibility = if (!item.isRead)
                android.view.View.VISIBLE else android.view.View.GONE
            b.root.alpha = if (item.isRead) 0.7f else 1f
            b.root.setOnClickListener { onItemClick(item) }
        }

        private fun iconFor(type: NotificationType) = when (type) {
            NotificationType.BOARDING   -> R.drawable.ic_child_boarding
            NotificationType.DROP       -> R.drawable.ic_child_drop
            NotificationType.DELAY      -> R.drawable.ic_delay
            NotificationType.EMERGENCY  -> R.drawable.ic_emergency
            NotificationType.SOS        -> R.drawable.ic_sos
            NotificationType.PAYMENT    -> R.drawable.ic_payment
            NotificationType.LOST_FOUND -> R.drawable.ic_lost_found
            else                        -> R.drawable.ic_notification
        }

        private fun formatTime(ts: Long): String {
            val now = System.currentTimeMillis()
            val diff = now - ts
            return when {
                diff < 60_000          -> "Just now"
                diff < 3_600_000       -> "${diff / 60_000}m ago"
                diff < 86_400_000      -> "${diff / 3_600_000}h ago"
                else                   -> SimpleDateFormat("dd MMM", Locale.getDefault()).format(Date(ts))
            }
        }
    }

    companion object {
        val DIFF_CALLBACK = object : DiffUtil.ItemCallback<NotificationItem>() {
            override fun areItemsTheSame(o: NotificationItem, n: NotificationItem) = o.id == n.id
            override fun areContentsTheSame(o: NotificationItem, n: NotificationItem) = o == n
        }
    }
}
