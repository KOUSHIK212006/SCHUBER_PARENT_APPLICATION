package com.schuber.parent.attendance

import androidx.activity.viewModels
import com.schuber.parent.R
import com.schuber.parent.attendance.adapters.AttendanceTimelineAdapter
import com.schuber.parent.common.BaseActivity
import com.schuber.parent.common.extensions.hide
import com.schuber.parent.common.extensions.show
import com.schuber.parent.databinding.ActivityAttendanceTimelineBinding

class AttendanceTimelineActivity : BaseActivity() {

    private lateinit var binding: ActivityAttendanceTimelineBinding
    private val viewModel: AttendanceViewModel by viewModels()
    private lateinit var adapter: AttendanceTimelineAdapter

    override fun getLayoutResId() = R.layout.activity_attendance_timeline

    override fun initViews() {
        binding = ActivityAttendanceTimelineBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        binding.toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }
        adapter = AttendanceTimelineAdapter()
        binding.rvTimeline.adapter = adapter
    }

    override fun setupObservers() {
        viewModel.records.observe(this) { records ->
            adapter.submitList(records)
            // Stats
            val total = records.size
            val present = records.count { it.overallStatus == "COMPLETE" }
            val absent = records.count { it.overallStatus == "ABSENT" }
            binding.tvTotalDays.text = "$total"
            binding.tvPresentDays.text = "$present"
            binding.tvAbsentDays.text = "$absent"
            val pct = if (total > 0) (present * 100 / total) else 0
            binding.tvAttendancePct.text = "$pct%"
            binding.progressAttendance.progress = pct
        }
        viewModel.isLoading.observe(this) { loading ->
            if (loading) binding.progressBar.show() else binding.progressBar.hide()
        }
    }

    override fun setupListeners() {
        binding.chipToday.setOnClickListener { /* filter today */ }
        binding.chipWeek.setOnClickListener { /* filter this week */ }
        binding.chipMonth.setOnClickListener { /* filter this month */ }
    }
}
