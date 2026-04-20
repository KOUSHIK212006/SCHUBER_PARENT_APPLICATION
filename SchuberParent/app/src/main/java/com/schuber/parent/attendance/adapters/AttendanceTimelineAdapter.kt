package com.schuber.parent.attendance.adapters

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.schuber.parent.R
import com.schuber.parent.attendance.models.AttendanceEventType
import com.schuber.parent.attendance.models.AttendanceRecord
import com.schuber.parent.databinding.ItemAttendanceTimelineBinding

class AttendanceTimelineAdapter :
    ListAdapter<AttendanceRecord, AttendanceTimelineAdapter.ViewHolder>(DIFF) {

    override fun onCreateViewHolder(p: ViewGroup, v: Int) = ViewHolder(
        ItemAttendanceTimelineBinding.inflate(LayoutInflater.from(p.context), p, false)
    )
    override fun onBindViewHolder(h: ViewHolder, pos: Int) = h.bind(getItem(pos))

    inner class ViewHolder(private val b: ItemAttendanceTimelineBinding) :
        RecyclerView.ViewHolder(b.root) {

        fun bind(record: AttendanceRecord) {
            b.tvDate.text = record.displayDate
            val (statusText, statusColor) = when (record.overallStatus) {
                "COMPLETE" -> Pair("Complete", "#4CAF50")
                "ABSENT"   -> Pair("Absent", "#FF5252")
                "PARTIAL"  -> Pair("Partial", "#FF9800")
                else       -> Pair("Unknown", "#B0B0B0")
            }
            b.tvOverallStatus.text = statusText
            b.tvOverallStatus.setTextColor(Color.parseColor(statusColor))

            if (record.events.isEmpty()) {
                b.tvNoEvents.visibility = android.view.View.VISIBLE
                b.rvEvents.visibility = android.view.View.GONE
            } else {
                b.tvNoEvents.visibility = android.view.View.GONE
                b.rvEvents.visibility = android.view.View.VISIBLE
                val eventAdapter = EventAdapter()
                b.rvEvents.layoutManager = LinearLayoutManager(b.root.context)
                b.rvEvents.adapter = eventAdapter
                eventAdapter.submitList(record.events)
            }
        }
    }

    companion object {
        val DIFF = object : DiffUtil.ItemCallback<AttendanceRecord>() {
            override fun areItemsTheSame(o: AttendanceRecord, n: AttendanceRecord) = o.id == n.id
            override fun areContentsTheSame(o: AttendanceRecord, n: AttendanceRecord) = o == n
        }
    }
}

class EventAdapter : ListAdapter<com.schuber.parent.attendance.models.AttendanceEvent,
        EventAdapter.VH>(EventDiff) {

    override fun onCreateViewHolder(p: ViewGroup, v: Int): VH {
        val view = LayoutInflater.from(p.context)
            .inflate(R.layout.item_attendance_event, p, false)
        return VH(view)
    }
    override fun onBindViewHolder(h: VH, pos: Int) = h.bind(getItem(pos), pos, itemCount)

    inner class VH(view: android.view.View) : RecyclerView.ViewHolder(view) {
        fun bind(event: com.schuber.parent.attendance.models.AttendanceEvent, pos: Int, total: Int) {
            itemView.findViewById<android.widget.TextView>(R.id.tvEventTime).text = event.time
            itemView.findViewById<android.widget.TextView>(R.id.tvEventLabel).text = labelFor(event.type)
            itemView.findViewById<android.widget.TextView>(R.id.tvEventLocation).text = event.location
            itemView.findViewById<android.widget.ImageView>(R.id.ivEventIcon).setImageResource(iconFor(event.type))
            // Hide bottom line for last item
            itemView.findViewById<android.view.View>(R.id.viewLine).visibility =
                if (pos == total - 1) android.view.View.INVISIBLE else android.view.View.VISIBLE
        }

        private fun labelFor(t: AttendanceEventType) = when (t) {
            AttendanceEventType.BOARDED          -> "Child Boarded"
            AttendanceEventType.IN_TRANSIT       -> "In Transit"
            AttendanceEventType.ARRIVED_SCHOOL   -> "Arrived at School"
            AttendanceEventType.DEPARTED_SCHOOL  -> "Left School"
            AttendanceEventType.DROPPED          -> "Child Dropped"
            AttendanceEventType.ABSENT           -> "Absent"
            AttendanceEventType.LATE             -> "Late"
        }

        private fun iconFor(t: AttendanceEventType) = when (t) {
            AttendanceEventType.BOARDED          -> R.drawable.ic_child_boarding
            AttendanceEventType.IN_TRANSIT       -> R.drawable.ic_van_marker
            AttendanceEventType.ARRIVED_SCHOOL   -> R.drawable.ic_school
            AttendanceEventType.DEPARTED_SCHOOL  -> R.drawable.ic_school
            AttendanceEventType.DROPPED          -> R.drawable.ic_child_drop
            AttendanceEventType.ABSENT           -> R.drawable.ic_absent
            AttendanceEventType.LATE             -> R.drawable.ic_delay
        }
    }

    companion object {
        val EventDiff = object : DiffUtil.ItemCallback<com.schuber.parent.attendance.models.AttendanceEvent>() {
            override fun areItemsTheSame(o: com.schuber.parent.attendance.models.AttendanceEvent,
                                         n: com.schuber.parent.attendance.models.AttendanceEvent) = o.id == n.id
            override fun areContentsTheSame(o: com.schuber.parent.attendance.models.AttendanceEvent,
                                             n: com.schuber.parent.attendance.models.AttendanceEvent) = o == n
        }
    }
}
