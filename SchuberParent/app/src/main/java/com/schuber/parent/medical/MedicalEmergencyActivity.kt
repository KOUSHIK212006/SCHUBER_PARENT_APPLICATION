package com.schuber.parent.medical

import android.content.Intent
import android.net.Uri
import androidx.activity.viewModels
import com.schuber.parent.R
import com.schuber.parent.common.BaseActivity
import com.schuber.parent.common.extensions.hide
import com.schuber.parent.common.extensions.show
import com.schuber.parent.common.extensions.toast
import com.schuber.parent.databinding.ActivityMedicalEmergencyBinding

class MedicalEmergencyActivity : BaseActivity() {

    private lateinit var binding: ActivityMedicalEmergencyBinding
    private val viewModel: MedicalViewModel by viewModels()

    override fun getLayoutResId() = R.layout.activity_medical_emergency

    override fun initViews() {
        binding = ActivityMedicalEmergencyBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        binding.toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }
        binding.tvChildName.text = "Child: Arjun Sharma"
    }

    override fun setupObservers() {
        viewModel.isLoading.observe(this) { loading ->
            binding.btnSendAlert.isEnabled = !loading
            if (loading) binding.progressBar.show() else binding.progressBar.hide()
        }
        viewModel.alertSent.observe(this) { sent ->
            if (sent) {
                binding.layoutSuccess.show()
                binding.layoutForm.hide()
                toast("Medical alert sent! Driver and school have been notified.")
            }
        }
    }

    override fun setupListeners() {
        binding.btnSendAlert.setOnClickListener {
            val symptoms = binding.etSymptoms.text?.toString()?.trim() ?: ""
            val notes = binding.etAdditionalNotes.text?.toString()?.trim() ?: ""
            if (symptoms.isEmpty()) {
                binding.tilSymptoms.error = "Please describe the symptoms"
                return@setOnClickListener
            }
            binding.tilSymptoms.error = null
            viewModel.sendMedicalAlert("Arjun", symptoms, "Current location")
        }
        binding.btnCallAmbulance.setOnClickListener {
            startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:108")))
        }
        binding.btnCallDriver.setOnClickListener {
            startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:+919876543210")))
        }
    }
}
