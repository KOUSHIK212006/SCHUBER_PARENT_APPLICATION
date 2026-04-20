package com.schuber.parent.settings

import com.schuber.parent.R
import com.schuber.parent.common.BaseActivity
import com.schuber.parent.common.extensions.toast
import com.schuber.parent.databinding.ActivityNotificationPreferencesBinding

class NotificationPreferencesActivity : BaseActivity() {
    private lateinit var binding: ActivityNotificationPreferencesBinding
    override fun getLayoutResId() = R.layout.activity_notification_preferences

    override fun initViews() {
        binding = ActivityNotificationPreferencesBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        binding.toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }
        binding.switchBoarding.isChecked   = sessionManager.notifBoarding
        binding.switchDrop.isChecked       = sessionManager.notifDrop
        binding.switchDelay.isChecked      = sessionManager.notifDelay
        binding.switchEmergency.isChecked  = sessionManager.notifEmergency
        binding.switchPromo.isChecked      = sessionManager.notifPromo
    }

    override fun setupObservers() {}

    override fun setupListeners() {
        binding.switchBoarding.setOnCheckedChangeListener  { _, v -> sessionManager.notifBoarding  = v }
        binding.switchDrop.setOnCheckedChangeListener      { _, v -> sessionManager.notifDrop      = v }
        binding.switchDelay.setOnCheckedChangeListener     { _, v -> sessionManager.notifDelay     = v }
        binding.switchEmergency.setOnCheckedChangeListener { _, v -> sessionManager.notifEmergency = v }
        binding.switchPromo.setOnCheckedChangeListener     { _, v -> sessionManager.notifPromo     = v }
        binding.btnSave.setOnClickListener { toast("Notification preferences saved"); finish() }
    }
}
