package com.schuber.parent.auth

import android.content.Intent
import android.os.Bundle
import androidx.lifecycle.lifecycleScope
import com.schuber.parent.R
import com.schuber.parent.common.BaseActivity
import com.schuber.parent.common.Constants
import com.schuber.parent.common.extensions.hide
import com.schuber.parent.common.extensions.show
import com.schuber.parent.databinding.ActivitySignupBinding
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SignupActivity : BaseActivity() {

    private lateinit var binding: ActivitySignupBinding

    override fun getLayoutResId() = R.layout.activity_signup
    override fun shouldShowSOSFab() = false

    override fun initViews() {
        binding = ActivitySignupBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }

    override fun setupObservers() {}

    override fun setupListeners() {
        binding.btnSignup.setOnClickListener { attemptSignup() }
        binding.tvLogin.setOnClickListener { finish() }
        binding.toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }
    }

    private fun attemptSignup() {
        val name = binding.etName.text?.toString()?.trim() ?: ""
        val email = binding.etEmail.text?.toString()?.trim() ?: ""
        val phone = binding.etPhone.text?.toString()?.trim() ?: ""
        val password = binding.etPassword.text?.toString() ?: ""
        val confirm = binding.etConfirmPassword.text?.toString() ?: ""

        binding.tilName.error = null
        binding.tilEmail.error = null
        binding.tilPhone.error = null
        binding.tilPassword.error = null
        binding.tilConfirmPassword.error = null

        if (name.isEmpty()) { binding.tilName.error = "Name is required"; return }
        if (email.isEmpty() || !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.tilEmail.error = "Valid email required"; return
        }
        if (phone.length < 10) { binding.tilPhone.error = "Valid phone required"; return }
        if (password.length < 6) { binding.tilPassword.error = "Min 6 characters"; return }
        if (password != confirm) { binding.tilConfirmPassword.error = "Passwords don't match"; return }
        if (!binding.cbTerms.isChecked) {
            binding.root.let {
                com.google.android.material.snackbar.Snackbar.make(it, "Please accept terms & conditions", com.google.android.material.snackbar.Snackbar.LENGTH_SHORT).show()
            }
            return
        }

        setLoading(true)
        lifecycleScope.launch {
            delay(Constants.MOCK_DELAY_MS)
            setLoading(false)
            val intent = Intent(this@SignupActivity, OTPVerificationActivity::class.java)
            intent.putExtra(Constants.EXTRA_PHONE_NUMBER, phone)
            startActivity(intent)
        }
    }

    private fun setLoading(loading: Boolean) {
        binding.btnSignup.isEnabled = !loading
        if (loading) { binding.progressBar.show(); binding.btnSignup.text = "" }
        else { binding.progressBar.hide(); binding.btnSignup.text = getString(R.string.create_account) }
    }
}
