package com.schuber.parent.dashboard.fragments

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.activityViewModels
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.bottomsheet.BottomSheetDialogFragment
import com.schuber.parent.R
import com.schuber.parent.common.Constants
import com.schuber.parent.dashboard.HomeDashboardViewModel
import com.schuber.parent.dashboard.VanStatus
import com.schuber.parent.dashboard.adapters.QuickAlertAdapter
import com.schuber.parent.databinding.FragmentStatusBottomSheetBinding
import com.schuber.parent.notifications.NotificationsActivity
import com.schuber.parent.tracking.FullScreenTrackingActivity

class StatusBottomSheetFragment : BottomSheetDialogFragment() {

    private var _binding: FragmentStatusBottomSheetBinding? = null
    private val binding get() = _binding!!
    private val viewModel: HomeDashboardViewModel by activityViewModels()
    private lateinit var alertAdapter: QuickAlertAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentStatusBottomSheetBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecycler()
        observeData()
        setupListeners()
    }

    private fun setupRecycler() {
        alertAdapter = QuickAlertAdapter { notification ->
            startActivity(Intent(requireContext(), NotificationsActivity::class.java))
        }
        binding.rvAlerts.adapter = alertAdapter
    }

    private fun observeData() {
        viewModel.vanStatus.observe(viewLifecycleOwner) { updateStatusUI(it) }
        viewModel.driver.observe(viewLifecycleOwner) { driver ->
            binding.tvDriverName.text = driver.name
            binding.tvDriverPhone.text = driver.phone
            binding.ratingBar.rating = driver.rating
            // Load driver photo
            // binding.ivDriverPhoto.loadCircleImage(driver.photoUrl)
        }
        viewModel.vehicle.observe(viewLifecycleOwner) { vehicle ->
            binding.tvVehicleNumber.text = vehicle.numberPlate
            binding.tvVehicleType.text = vehicle.type
        }
        viewModel.quickAlerts.observe(viewLifecycleOwner) { alerts ->
            alertAdapter.submitList(alerts)
            binding.tvAlertCount.text = "${alerts.count { !it.isRead }} new"
        }
    }

    private fun updateStatusUI(status: VanStatus) {
        binding.tvStatus.text = status.displayText
        binding.tvEta.text = if (status.etaMinutes > 0)
            "Arriving in ${status.etaMinutes} min" else "Arriving now"
        binding.tvLastUpdated.text = "Updated just now"

        val (iconRes, color) = when (status.status) {
            "CHILD_BOARDED"   -> Pair(R.drawable.ic_child_boarding, "#4CAF50")
            "ARRIVED_SCHOOL"  -> Pair(R.drawable.ic_school, "#2196F3")
            "CHILD_DROPPED"   -> Pair(R.drawable.ic_child_drop, "#9C27B0")
            "ARRIVING"        -> Pair(R.drawable.ic_van_marker, "#FF9800")
            else              -> Pair(R.drawable.ic_van_marker, "#FF9800")
        }
        binding.ivStatusIcon.setImageResource(iconRes)
        binding.tvStatus.setTextColor(android.graphics.Color.parseColor(color))
        binding.tvSpeed.text = "${status.speed.toInt()} km/h"
    }

    private fun setupListeners() {
        binding.btnCallDriver.setOnClickListener {
            val phone = viewModel.driver.value?.phone ?: Constants.MOCK_DRIVER_PHONE
            val intent = Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phone"))
            startActivity(intent)
        }
        binding.btnFullTrip.setOnClickListener {
            startActivity(Intent(requireContext(), FullScreenTrackingActivity::class.java))
        }
        binding.btnViewAllAlerts.setOnClickListener {
            startActivity(Intent(requireContext(), NotificationsActivity::class.java))
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
