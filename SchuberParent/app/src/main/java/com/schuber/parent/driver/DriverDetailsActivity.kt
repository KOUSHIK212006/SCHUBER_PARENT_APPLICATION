package com.schuber.parent.driver

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import com.schuber.parent.R
import com.schuber.parent.common.BaseActivity
import com.schuber.parent.common.Constants
import com.schuber.parent.databinding.ActivityDriverDetailsBinding
import com.schuber.parent.driver.models.mockDriver
import com.schuber.parent.driver.models.mockVehicle
import com.schuber.parent.tracking.FullScreenTrackingActivity

class DriverDetailsActivity : BaseActivity() {

    private lateinit var binding: ActivityDriverDetailsBinding

    override fun getLayoutResId() = R.layout.activity_driver_details

    override fun initViews() {
        binding = ActivityDriverDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        binding.toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }

        val driver = mockDriver()
        val vehicle = mockVehicle()

        binding.apply {
            tvDriverName.text = driver.name
            tvDriverPhone.text = driver.phone
            tvExperience.text = "Experience: ${driver.experience}"
            tvLicense.text = "License: ${driver.licenseNumber}"
            ratingBar.rating = driver.rating
            tvRatingValue.text = "${driver.rating} ★"
            tvTotalTrips.text = "${driver.totalTrips} trips"
            tvVerified.text = if (driver.isVerified) "✓ Verified" else "Not Verified"

            tvVehicleNumber.text = vehicle.numberPlate
            tvVehicleType.text = "${vehicle.type} • Capacity: ${vehicle.capacity}"
            tvVehicleModel.text = vehicle.model
            tvVehicleColor.text = "Color: ${vehicle.color}"
            tvInsuranceExpiry.text = "Insurance: ${vehicle.insuranceExpiry}"
            tvRcExpiry.text = "RC: ${vehicle.rcExpiry}"

            tvRouteName.text = Constants.MOCK_ROUTE_NAME
        }
    }

    override fun setupObservers() {}

    override fun setupListeners() {
        binding.btnCallDriver.setOnClickListener {
            val phone = mockDriver().phone
            startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:$phone")))
        }
        binding.btnTrackVehicle.setOnClickListener {
            startActivity(Intent(this, FullScreenTrackingActivity::class.java))
        }
        binding.btnWhatsapp.setOnClickListener {
            val phone = mockDriver().phone.replace(" ", "").replace("+", "")
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://wa.me/$phone"))
            startActivity(intent)
        }
    }
}
