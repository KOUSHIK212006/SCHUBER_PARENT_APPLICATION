package com.schuber.parent.emergency

import android.os.Bundle
import androidx.activity.viewModels
import com.schuber.parent.R
import com.schuber.parent.common.BaseActivity
import com.schuber.parent.common.extensions.hide
import com.schuber.parent.common.extensions.show
import com.schuber.parent.common.extensions.toast
import com.schuber.parent.databinding.ActivityEmergencyScreenBinding
import com.schuber.parent.emergency.adapters.EmergencyUpdateAdapter

class EmergencyScreenActivity : BaseActivity() {

    private lateinit var binding: ActivityEmergencyScreenBinding
    private val viewModel: EmergencyViewModel by viewModels()
    private lateinit var updatesAdapter: EmergencyUpdateAdapter
    private var selectedAlertType = "GENERAL"
    private var alertSentId: String? = null

    override fun getLayoutResId() = R.layout.activity_emergency_screen
    override fun shouldShowSOSFab() = false  // No duplicate SOS on emergency screen

    override fun initViews() {
        binding = ActivityEmergencyScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        binding.toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }

        updatesAdapter = EmergencyUpdateAdapter()
        binding.rvUpdates.adapter = updatesAdapter
        showPreSendUI()
    }

    override fun setupObservers() {
        viewModel.isLoading.observe(this) { loading ->
            if (loading) binding.progressBar.show() else binding.progressBar.hide()
            binding.btnSendSOS.isEnabled = !loading
        }
        viewModel.alertSent.observe(this) { sent ->
            if (sent) showPostSendUI()
        }
        viewModel.sosAlert.observe(this) { alert ->
            alertSentId = alert.id
            binding.tvAlertId.text = "Alert ID: ${alert.id.take(12)}"
        }
        viewModel.updates.observe(this) { updates ->
            updatesAdapter.submitList(updates)
            binding.rvUpdates.scrollToPosition(updates.size - 1)
        }
    }

    override fun setupListeners() {
        // Alert type chips
        binding.chipAccident.setOnClickListener { selectedAlertType = "ACCIDENT"; updateChipSelection("ACCIDENT") }
        binding.chipDelay.setOnClickListener { selectedAlertType = "DELAY"; updateChipSelection("DELAY") }
        binding.chipMedical.setOnClickListener { selectedAlertType = "MEDICAL"; updateChipSelection("MEDICAL") }
        binding.chipGeneral.setOnClickListener { selectedAlertType = "GENERAL"; updateChipSelection("GENERAL") }

        binding.btnSendSOS.setOnClickListener {
            val message = binding.etEmergencyMessage.text?.toString()?.trim() ?: ""
            viewModel.sendSOSAlert(
                alertType = selectedAlertType,
                childId = sessionManager.selectedChildId ?: "s001",
                message = message.ifEmpty { "Emergency reported by parent" },
                lat = 12.9352,
                lng = 77.6245
            )
        }
        binding.btnCancelSOS.setOnClickListener {
            alertSentId?.let { id ->
                viewModel.cancelSOS(id)
                toast("SOS cancelled")
                finish()
            }
        }
    }

    private fun showPreSendUI() {
        binding.layoutPreSend.show()
        binding.layoutPostSend.hide()
        updateChipSelection("GENERAL")
    }

    private fun showPostSendUI() {
        binding.layoutPreSend.hide()
        binding.layoutPostSend.show()
    }

    private fun updateChipSelection(type: String) {
        val chips = mapOf(
            "ACCIDENT" to binding.chipAccident,
            "DELAY"    to binding.chipDelay,
            "MEDICAL"  to binding.chipMedical,
            "GENERAL"  to binding.chipGeneral
        )
        chips.forEach { (t, chip) ->
            chip.isChecked = t == type
        }
    }
}
