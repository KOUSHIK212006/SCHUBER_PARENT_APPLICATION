package com.schuber.parent.settings

import com.schuber.parent.R
import com.schuber.parent.common.BaseActivity
import com.schuber.parent.common.extensions.hide
import com.schuber.parent.common.extensions.show
import com.schuber.parent.common.extensions.toast
import com.schuber.parent.databinding.ActivityProfileSettingsBinding

class ProfileSettingsActivity : BaseActivity() {
    private lateinit var binding: ActivityProfileSettingsBinding
    override fun getLayoutResId() = R.layout.activity_profile_settings

    override fun initViews() {
        binding = ActivityProfileSettingsBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        binding.toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }
        binding.etName.setText(sessionManager.parentName)
        binding.etEmail.setText(sessionManager.parentEmail)
        binding.etPhone.setText(sessionManager.parentPhone)
    }

    override fun setupObservers() {}

    override fun setupListeners() {
        binding.btnSave.setOnClickListener {
            val name = binding.etName.text?.toString()?.trim() ?: ""
            if (name.isEmpty()) { binding.tilName.error = "Name required"; return@setOnClickListener }
            sessionManager.parentName = name
            sessionManager.parentEmail = binding.etEmail.text?.toString()?.trim()
            sessionManager.parentPhone = binding.etPhone.text?.toString()?.trim()
            toast("Profile updated!")
            finish()
        }
        binding.ivPhoto.setOnClickListener { toast("Photo picker — coming soon") }
    }
}
