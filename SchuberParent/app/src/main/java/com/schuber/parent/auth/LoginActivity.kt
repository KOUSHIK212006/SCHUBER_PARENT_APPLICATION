package com.schuber.parent.auth

import android.content.Intent
import android.os.Bundle
import android.text.method.PasswordTransformationMethod
import android.view.View
import androidx.lifecycle.lifecycleScope
import com.schuber.parent.R
import com.schuber.parent.common.BaseActivity
import com.schuber.parent.common.Constants
import com.schuber.parent.common.extensions.hide
import com.schuber.parent.common.extensions.show
import com.schuber.parent.common.extensions.showSnackbar
import com.schuber.parent.common.extensions.toast
import com.schuber.parent.dashboard.HomeDashboardActivity
import com.schuber.parent.databinding.ActivityLoginBinding
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class LoginActivity : BaseActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun getLayoutResId() = R.layout.activity_login
    override fun shouldShowSOSFab() = false

    override fun initViews() {
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }

    override fun setupObservers() {}

    override fun setupListeners() {
        binding.btnLogin.setOnClickListener { attemptLogin() }
        binding.tvSignup.setOnClickListener {
            startActivity(Intent(this, SignupActivity::class.java))
        }
        binding.tvForgotPassword.setOnClickListener {
            binding.root.showSnackbar("Password reset email sent to your registered address.")
        }
        binding.ivTogglePassword.setOnClickListener {
            val isVisible = binding.etPassword.transformationMethod == null
            binding.etPassword.transformationMethod =
                if (isVisible) PasswordTransformationMethod.getInstance() else null
            binding.ivTogglePassword.setImageResource(
                if (isVisible) R.drawable.ic_eye_off else R.drawable.ic_eye
            )
            binding.etPassword.setSelection(binding.etPassword.text?.length ?: 0)
        }
    }

    private fun attemptLogin() {
        val email = binding.etEmail.text?.toString()?.trim() ?: ""
        val password = binding.etPassword.text?.toString() ?: ""

        if (email.isEmpty()) { binding.tilEmail.error = "Email is required"; return }
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.tilEmail.error = "Enter a valid email"; return
        }
        if (password.isEmpty()) { binding.tilPassword.error = "Password is required"; return }
        if (password.length < 6) { binding.tilPassword.error = "Minimum 6 characters"; return }

        binding.tilEmail.error = null
        binding.tilPassword.error = null

        setLoading(true)
        lifecycleScope.launch {
            delay(Constants.MOCK_DELAY_MS)
            // Mock: accept any credentials
            sessionManager.saveSession(
                token = "mock_token_${System.currentTimeMillis()}",
                parentId = "parent_001",
                name = "Parent User",
                email = email,
                phone = "+91 98765 43210"
            )
            sessionManager.selectedChildId = "student_001"
            setLoading(false)
            goToDashboard()
        }
    }

    private fun setLoading(loading: Boolean) {
        binding.btnLogin.isEnabled = !loading
        if (loading) {
            binding.progressBar.show()
            binding.btnLogin.text = ""
        } else {
            binding.progressBar.hide()
            binding.btnLogin.text = getString(R.string.login)
        }
    }

    private fun goToDashboard() {
        val intent = Intent(this, HomeDashboardActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }
}
