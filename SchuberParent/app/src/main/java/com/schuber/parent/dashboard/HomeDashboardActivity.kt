package com.schuber.parent.dashboard

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.activity.viewModels
import androidx.core.view.GravityCompat
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.schuber.parent.R
import com.schuber.parent.attendance.AttendanceTimelineActivity
import com.schuber.parent.common.BaseActivity
import com.schuber.parent.common.Constants
import com.schuber.parent.common.extensions.show
import com.schuber.parent.common.extensions.hide
import com.schuber.parent.dashboard.fragments.LiveMapFragment
import com.schuber.parent.dashboard.fragments.StatusBottomSheetFragment
import com.schuber.parent.databinding.ActivityHomeDashboardBinding
import com.schuber.parent.driver.DriverDetailsActivity
import com.schuber.parent.lostfound.LostFoundActivity
import com.schuber.parent.medical.MedicalEmergencyActivity
import com.schuber.parent.notifications.NotificationsActivity
import com.schuber.parent.payments.SubscriptionActivity
import com.schuber.parent.settings.SettingsActivity
import com.schuber.parent.student.StudentListActivity
import com.schuber.parent.tracking.FullScreenTrackingActivity
import com.schuber.parent.ai.AIChatActivity

class HomeDashboardActivity : BaseActivity() {

    private lateinit var binding: ActivityHomeDashboardBinding
    private val viewModel: HomeDashboardViewModel by viewModels()
    private lateinit var liveMapFragment: LiveMapFragment
    private lateinit var bottomSheetBehavior: BottomSheetBehavior<*>

    override fun getLayoutResId() = R.layout.activity_home_dashboard

    override fun initViews() {
        binding = ActivityHomeDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        setupMap()
        setupBottomSheet()
        setupDrawer()
        updateChildInfo()
    }

    private fun setupMap() {
        liveMapFragment = LiveMapFragment()
        supportFragmentManager.beginTransaction()
            .replace(R.id.mapContainer, liveMapFragment)
            .commit()
    }

    private fun setupBottomSheet() {
        bottomSheetBehavior = BottomSheetBehavior.from(binding.bottomSheet)
        bottomSheetBehavior.apply {
            peekHeight = resources.getDimensionPixelSize(R.dimen.bottom_sheet_peek_height)
            state = BottomSheetBehavior.STATE_COLLAPSED
            isHideable = false
        }
        // Embed status fragment
        if (supportFragmentManager.findFragmentById(R.id.statusContainer) == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.statusContainer, StatusBottomSheetFragment())
                .commit()
        }
        binding.ivExpandCollapse.setOnClickListener {
            bottomSheetBehavior.state =
                if (bottomSheetBehavior.state == BottomSheetBehavior.STATE_EXPANDED)
                    BottomSheetBehavior.STATE_COLLAPSED
                else BottomSheetBehavior.STATE_EXPANDED
        }
        bottomSheetBehavior.addBottomSheetCallback(object :
            BottomSheetBehavior.BottomSheetCallback() {
            override fun onStateChanged(view: android.view.View, newState: Int) {
                binding.ivExpandCollapse.setImageResource(
                    if (newState == BottomSheetBehavior.STATE_EXPANDED)
                        R.drawable.ic_chevron_down else R.drawable.ic_chevron_up
                )
            }
            override fun onSlide(view: android.view.View, slideOffset: Float) {}
        })
    }

    private fun setupDrawer() {
        binding.ivMenu.setOnClickListener {
            binding.drawerLayout.openDrawer(GravityCompat.START)
        }
        binding.navView.setNavigationItemSelectedListener { item ->
            binding.drawerLayout.closeDrawer(GravityCompat.START)
            when (item.itemId) {
                R.id.nav_profile     -> startActivity(Intent(this, SettingsActivity::class.java))
                R.id.nav_students    -> startActivity(Intent(this, StudentListActivity::class.java))
                R.id.nav_tracking    -> startActivity(Intent(this, FullScreenTrackingActivity::class.java))
                R.id.nav_attendance  -> startActivity(Intent(this, AttendanceTimelineActivity::class.java))
                R.id.nav_driver      -> startActivity(Intent(this, DriverDetailsActivity::class.java))
                R.id.nav_payments    -> startActivity(Intent(this, SubscriptionActivity::class.java))
                R.id.nav_lost_found  -> startActivity(Intent(this, LostFoundActivity::class.java))
                R.id.nav_medical     -> startActivity(Intent(this, MedicalEmergencyActivity::class.java))
                R.id.nav_ai_chat     -> startActivity(Intent(this, AIChatActivity::class.java))
                R.id.nav_settings    -> startActivity(Intent(this, SettingsActivity::class.java))
                R.id.nav_logout      -> logout()
            }
            true
        }
    }

    private fun updateChildInfo() {
        val name = sessionManager.parentName ?: "Parent"
        binding.tvGreeting.text = "Hello, ${name.split(" ").firstOrNull() ?: name} 👋"
        binding.tvChildName.text = "Arjun" // TODO: load from selected child
        binding.tvSchoolName.text = "Delhi Public School"
    }

    override fun setupObservers() {
        viewModel.isLoading.observe(this) { loading ->
            if (loading) binding.loadingOverlay.show() else binding.loadingOverlay.hide()
        }
        viewModel.vanStatus.observe(this) { status ->
            binding.tvEtaChip.text = if (status.etaMinutes > 0)
                "${status.etaMinutes} min away" else "Arriving"
        }
    }

    override fun setupListeners() {
        binding.btnCenterMap.setOnClickListener { liveMapFragment.centerOnVan() }
        binding.btnZoomIn.setOnClickListener { liveMapFragment.zoomIn() }
        binding.btnZoomOut.setOnClickListener { liveMapFragment.zoomOut() }
        binding.btnNotifications.setOnClickListener {
            startActivity(Intent(this, NotificationsActivity::class.java))
        }
        binding.chipChild.setOnClickListener {
            startActivity(Intent(this, StudentListActivity::class.java))
        }
        binding.fabRefresh.setOnClickListener { viewModel.refreshData() }
    }

    override fun onResume() {
        super.onResume()
        viewModel.startLiveTracking()
    }

    override fun onPause() {
        super.onPause()
        viewModel.stopLiveTracking()
    }

    override fun onBackPressed() {
        if (binding.drawerLayout.isDrawerOpen(GravityCompat.START)) {
            binding.drawerLayout.closeDrawer(GravityCompat.START)
        } else {
            super.onBackPressed()
        }
    }
}
