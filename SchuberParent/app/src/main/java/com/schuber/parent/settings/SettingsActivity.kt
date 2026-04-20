package com.schuber.parent.settings

import android.content.Intent
import com.schuber.parent.R
import com.schuber.parent.common.BaseActivity
import com.schuber.parent.databinding.ActivitySettingsBinding
import com.schuber.parent.location.PickupDropActivity
import com.schuber.parent.payments.SubscriptionActivity
import com.schuber.parent.student.StudentListActivity

class SettingsActivity : BaseActivity() {
    private lateinit var binding: ActivitySettingsBinding
    override fun getLayoutResId() = R.layout.activity_settings

    override fun initViews() {
        binding = ActivitySettingsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        binding.toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }
        binding.tvParentName.text = sessionManager.parentName ?: "Parent"
        binding.tvParentEmail.text = sessionManager.parentEmail ?: ""
    }

    override fun setupObservers() {}

    override fun setupListeners() {
        binding.rowProfile.setOnClickListener         { startActivity(Intent(this, ProfileSettingsActivity::class.java)) }
        binding.rowNotifications.setOnClickListener   { startActivity(Intent(this, NotificationPreferencesActivity::class.java)) }
        binding.rowStudents.setOnClickListener        { startActivity(Intent(this, StudentListActivity::class.java)) }
        binding.rowPickupDrop.setOnClickListener      { startActivity(Intent(this, PickupDropActivity::class.java)) }
        binding.rowSubscription.setOnClickListener    { startActivity(Intent(this, SubscriptionActivity::class.java)) }
        binding.rowHelp.setOnClickListener            { startActivity(Intent(this, HelpFaqActivity::class.java)) }
        binding.rowSupport.setOnClickListener         { startActivity(Intent(this, SupportActivity::class.java)) }
        binding.rowLogout.setOnClickListener          {
            androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle("Logout")
                .setMessage("Are you sure you want to logout?")
                .setPositiveButton("Logout") { _, _ -> logout() }
                .setNegativeButton("Cancel", null)
                .show()
        }
    }
}
