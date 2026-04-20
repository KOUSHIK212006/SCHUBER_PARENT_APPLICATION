package com.schuber.parent.settings

import android.content.Intent
import android.net.Uri
import com.schuber.parent.R
import com.schuber.parent.common.BaseActivity
import com.schuber.parent.common.extensions.hide
import com.schuber.parent.common.extensions.show
import com.schuber.parent.common.extensions.toast
import com.schuber.parent.databinding.ActivitySupportBinding

class SupportActivity : BaseActivity() {
    private lateinit var binding: ActivitySupportBinding
    override fun getLayoutResId() = R.layout.activity_support

    override fun initViews() {
        binding = ActivitySupportBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)
        binding.toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }
        binding.etName.setText(sessionManager.parentName)
        binding.etEmail.setText(sessionManager.parentEmail)
    }

    override fun setupObservers() {}

    override fun setupListeners() {
        binding.btnSubmit.setOnClickListener {
            val name    = binding.etName.text?.toString()?.trim() ?: ""
            val email   = binding.etEmail.text?.toString()?.trim() ?: ""
            val message = binding.etMessage.text?.toString()?.trim() ?: ""
            if (name.isEmpty())    { binding.tilName.error    = "Required"; return@setOnClickListener }
            if (email.isEmpty())   { binding.tilEmail.error   = "Required"; return@setOnClickListener }
            if (message.isEmpty()) { binding.tilMessage.error = "Required"; return@setOnClickListener }
            binding.tilName.error = null; binding.tilEmail.error = null; binding.tilMessage.error = null
            binding.progressBar.show()
            binding.root.postDelayed({
                binding.progressBar.hide()
                binding.layoutSuccess.show()
                binding.layoutForm.hide()
            }, 1200)
        }
        binding.btnCallSupport.setOnClickListener {
            startActivity(Intent(Intent.ACTION_DIAL, Uri.parse("tel:+918001234567")))
        }
        binding.btnEmailSupport.setOnClickListener {
            val intent = Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:support@schuber.app"))
            intent.putExtra(Intent.EXTRA_SUBJECT, "Schuber Support Request")
            startActivity(intent)
        }
    }
}
