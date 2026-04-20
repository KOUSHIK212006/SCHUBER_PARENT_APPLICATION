package com.schuber.parent.notifications.adapters

import android.graphics.Color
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

class NotificationAdapter(
    private val onItemClick: (NotificationItem) -> Unit,
    private val onMarkRead: (String) -> Unit
) : ListAdapter<NotificationItem, NotificationAdapter.VH>(DIFF) {

    override fun onCreateViewHolder(p: ViewGroup, v: Int) = VH(
        ItemNotificationBinding.inflate(LayoutInflater.from(p.context), p, false)
    )
    override fun onBindViewHolder(h: VH, pos: Int) = h.bind(getItem(pos))

    inner class VH(private val b: ItemNotificationBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(item: NotificationItem) {
            b.tvTitle.text = item.title
            b.tvBody.text = item.body
            b.tvTime.text = formatTime(item.timestamp)
            b.ivIcon.setImageResource(iconFor(item.type))
            b.indicatorUnread.visibility =
                if (!item.isRead) android.view.View.VISIBLE else android.view.View.GONE
            b.tvTitle.setTypeface(null,
                if (!item.isRead) android.graphics.Typeface.BOLD else android.graphics.Typeface.NORMAL)
            b.root.alpha = if (item.isRead) 0.75f else 1f
            // Tint icon container bg based on type
            b.ivIconContainer.setCardBackgroundColor(Color.parseColor(colorFor(item.type)))
            b.root.setOnClickListener { onMarkRead(item.id); onItemClick(item) }
        }

        private fun iconFor(t: NotificationType) = when (t) {
            NotificationType.BOARDING   -> R.drawable.ic_child_boarding
            NotificationType.DROP       -> R.drawable.ic_child_drop
            NotificationType.DELAY      -> R.drawable.ic_delay
            NotificationType.EMERGENCY  -> R.drawable.ic_emergency
            NotificationType.SOS        -> R.drawable.ic_sos
            NotificationType.PAYMENT    -> R.drawable.ic_payment
            NotificationType.LOST_FOUND -> R.drawable.ic_lost_found
            else                        -> R.drawable.ic_notification
        }

        private fun colorFor(t: NotificationType) = when (t) {
            NotificationType.BOARDING   -> "#1A4CAF50"
            NotificationType.DROP       -> "#1A9C27B0"
            NotificationType.DELAY      -> "#1AFF9800"
            NotificationType.EMERGENCY  -> "#1AFF5252"
            NotificationType.SOS        -> "#1AFF5252"
            NotificationType.PAYMENT    -> "#1A2196F3"
            else                        -> "#1A607D8B"
        }

        private fun formatTime(ts: Long): String {
            val diff = System.currentTimeMillis() - ts
            return when {
                diff < 60_000      -> "Just now"
                diff < 3_600_000   -> "${diff / 60_000}m ago"
                diff < 86_400_000  -> "${diff / 3_600_000}h ago"
                else               -> SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault()).format(Date(ts))
            }
        }
    }

    companion object {
        val DIFF = object : DiffUtil.ItemCallback<NotificationItem>() {
            override fun areItemsTheSame(o: NotificationItem, n: NotificationItem) = o.id == n.id
            override fun areContentsTheSame(o: NotificationItem, n: NotificationItem) = o == n
        }
    }
}
