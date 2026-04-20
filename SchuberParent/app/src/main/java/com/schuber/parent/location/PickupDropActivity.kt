package com.schuber.parent.location

import android.app.TimePickerDialog
import android.os.Bundle
import androidx.activity.viewModels
import com.schuber.parent.R
import com.schuber.parent.common.BaseActivity
import com.schuber.parent.common.extensions.hide
import com.schuber.parent.common.extensions.show
import com.schuber.parent.common.extensions.toast
import com.schuber.parent.databinding.ActivityPickupDropBinding
import java.util.Calendar
import java.util.Locale

class PickupDropActivity : BaseActivity() {

    private lateinit var binding: ActivityPickupDropBinding
    private val viewModel: PickupDropViewModel by viewModels()

    override fun getLayoutResId() = R.layout.activity_pickup_drop

    override fun initViews() {
        binding = ActivityPickupDropBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        binding.toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }
    }

    override fun setupObservers() {
        viewModel.pickupLocation.observe(this) { loc ->
            binding.tvPickupAddress.text = loc.address.ifEmpty { "Tap to set pickup location" }
            binding.tvPickupTime.text = loc.time.ifEmpty { "Set time" }
        }
        viewModel.dropLocation.observe(this) { loc ->
            binding.tvDropAddress.text = loc.address.ifEmpty { "Tap to set drop location" }
            binding.tvDropTime.text = loc.time.ifEmpty { "Set time" }
        }
        viewModel.isLoading.observe(this) { loading ->
            if (loading) binding.progressBar.show() else binding.progressBar.hide()
            binding.btnSave.isEnabled = !loading
        }
        viewModel.saveSuccess.observe(this) { success ->
            if (success) {
                toast("Pickup & drop locations saved!")
                finish()
            }
        }
    }

    override fun setupListeners() {
        binding.cardPickupLocation.setOnClickListener { openMapPicker("pickup") }
        binding.cardDropLocation.setOnClickListener { openMapPicker("drop") }
        binding.tvPickupTime.setOnClickListener { showTimePicker(isPickup = true) }
        binding.tvDropTime.setOnClickListener { showTimePicker(isPickup = false) }
        binding.btnSave.setOnClickListener { viewModel.saveLocations() }
    }

    private fun openMapPicker(mode: String) {
        val fragment = MapPickerFragment.newInstance(mode)
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .addToBackStack(null)
            .commit()
        binding.fragmentContainer.show()
        binding.scrollContent.hide()
    }

    private fun showTimePicker(isPickup: Boolean) {
        val cal = Calendar.getInstance()
        TimePickerDialog(
            this,
            { _, hour, minute ->
                val amPm = if (hour < 12) "AM" else "PM"
                val h = if (hour % 12 == 0) 12 else hour % 12
                val timeStr = String.format(Locale.getDefault(), "%02d:%02d %s", h, minute, amPm)
                if (isPickup) viewModel.setPickupTime(timeStr)
                else viewModel.setDropTime(timeStr)
            },
            cal.get(Calendar.HOUR_OF_DAY),
            cal.get(Calendar.MINUTE),
            false
        ).show()
    }

    override fun onBackPressed() {
        if (supportFragmentManager.backStackEntryCount > 0) {
            supportFragmentManager.popBackStack()
            binding.fragmentContainer.hide()
            binding.scrollContent.show()
        } else {
            super.onBackPressed()
        }
    }
}
