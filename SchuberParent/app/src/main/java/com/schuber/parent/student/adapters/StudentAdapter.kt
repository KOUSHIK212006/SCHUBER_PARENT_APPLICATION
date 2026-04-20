package com.schuber.parent.student.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.schuber.parent.databinding.ItemStudentBinding
import com.schuber.parent.student.models.Student

class StudentAdapter(
    private val onItemClick: (Student) -> Unit,
    private val onToggleActive: (Student) -> Unit
) : ListAdapter<Student, StudentAdapter.ViewHolder>(DIFF) {

    override fun onCreateViewHolder(p: ViewGroup, v: Int) = ViewHolder(
        ItemStudentBinding.inflate(LayoutInflater.from(p.context), p, false)
    )
    override fun onBindViewHolder(h: ViewHolder, pos: Int) = h.bind(getItem(pos))

    inner class ViewHolder(private val b: ItemStudentBinding) :
        RecyclerView.ViewHolder(b.root) {
        fun bind(s: Student) {
            b.tvStudentName.text = s.name
            b.tvSchool.text = s.school
            b.tvClass.text = s.classSection
            b.tvRoute.text = s.routeName
            b.tvDriver.text = "Driver: ${s.driverName}"
            b.tvVehicle.text = s.vehicleNumber
            b.switchActive.isChecked = s.isActive
            b.tvStatus.text = if (s.isActive) "Active" else "Inactive"
            b.tvStatus.setTextColor(
                if (s.isActive) android.graphics.Color.parseColor("#4CAF50")
                else android.graphics.Color.parseColor("#B0B0B0")
            )
            // Avatar initials
            b.tvInitials.text = s.name.split(" ").mapNotNull { it.firstOrNull()?.toString() }
                .take(2).joinToString("")
            b.root.setOnClickListener { onItemClick(s) }
            b.switchActive.setOnCheckedChangeListener { _, _ -> onToggleActive(s) }
        }
    }

    companion object {
        val DIFF = object : DiffUtil.ItemCallback<Student>() {
            override fun areItemsTheSame(o: Student, n: Student) = o.id == n.id
            override fun areContentsTheSame(o: Student, n: Student) = o == n
        }
    }
}
