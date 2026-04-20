package com.schuber.parent.emergency.adapters

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.schuber.parent.databinding.ItemEmergencyUpdateBinding
import com.schuber.parent.emergency.EmergencyUpdate
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class EmergencyUpdateAdapter :
    ListAdapter<EmergencyUpdate, EmergencyUpdateAdapter.VH>(DIFF) {

    override fun onCreateViewHolder(p: ViewGroup, v: Int) = VH(
        ItemEmergencyUpdateBinding.inflate(LayoutInflater.from(p.context), p, false)
    )
    override fun onBindViewHolder(h: VH, pos: Int) = h.bind(getItem(pos))

    inner class VH(private val b: ItemEmergencyUpdateBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(u: EmergencyUpdate) {
            b.tvUpdateMessage.text = u.message
            b.tvUpdateTime.text = SimpleDateFormat("hh:mm:ss a", Locale.getDefault()).format(Date(u.timestamp))
            val color = when (u.type) {
                "SUCCESS" -> "#4CAF50"
                "WARNING" -> "#FF9800"
                else      -> "#B0B0B0"
            }
            b.viewIndicator.setBackgroundColor(Color.parseColor(color))
        }
    }

    companion object {
        val DIFF = object : DiffUtil.ItemCallback<EmergencyUpdate>() {
            override fun areItemsTheSame(o: EmergencyUpdate, n: EmergencyUpdate) = o.id == n.id
            override fun areContentsTheSame(o: EmergencyUpdate, n: EmergencyUpdate) = o == n
        }
    }
}
