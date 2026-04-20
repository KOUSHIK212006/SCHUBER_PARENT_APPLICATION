package com.schuber.parent.auth

import android.content.Intent
import android.os.CountDownTimer
import android.text.Editable
import android.text.TextWatcher
import android.view.KeyEvent
import android.view.View
import androidx.lifecycle.lifecycleScope
import com.schuber.parent.R
import com.schuber.parent.common.BaseActivity
import com.schuber.parent.common.Constants
import com.schuber.parent.common.extensions.hide
import com.schuber.parent.common.extensions.show
import com.schuber.parent.dashboard.HomeDashboardActivity
import com.schuber.parent.databinding.ActivityOtpVerificationBinding
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class OTPVerificationActivity : BaseActivity() {

    private lateinit var binding: ActivityOtpVerificationBinding
    private var countDownTimer: CountDownTimer? = null
    private val otpFields get() = listOf(binding.etOtp1, binding.etOtp2, binding.etOtp3,
        binding.etOtp4, binding.etOtp5, binding.etOtp6)

    override fun getLayoutResId() = R.layout.activity_otp_verification
    override fun shouldShowSOSFab() = false

    override fun initViews() {
        binding = ActivityOtpVerificationBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val phone = intent.getStringExtra(Constants.EXTRA_PHONE_NUMBER) ?: ""
        binding.tvPhoneHint.text = "OTP sent to +91 ${phone.takeLast(6).padStart(phone.length, '*')}"
        startCountdown()
        setupOTPFields()
    }

    override fun setupObservers() {}

    override fun setupListeners() {
        binding.btnVerify.setOnClickListener { verifyOTP() }
        binding.tvResend.setOnClickListener {
            startCountdown()
            binding.root.let {
                com.google.android.material.snackbar.Snackbar.make(it, "OTP resent!", com.google.android.material.snackbar.Snackbar.LENGTH_SHORT).show()
            }
        }
        binding.toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }
    }

    private fun setupOTPFields() {
        otpFields.forEachIndexed { index, editText ->
            editText.addTextChangedListener(object : TextWatcher {
                override fun beforeTextChanged(s: CharSequence?, st: Int, c: Int, a: Int) {}
                override fun onTextChanged(s: CharSequence?, st: Int, b: Int, c: Int) {}
                override fun afterTextChanged(s: Editable?) {
                    if (s?.length == 1 && index < otpFields.size - 1) {
                        otpFields[index + 1].requestFocus()
                    }
                }
            })
            editText.setOnKeyListener { _, keyCode, event ->
                if (keyCode == KeyEvent.KEYCODE_DEL && event.action == KeyEvent.ACTION_DOWN
                    && editText.text.isNullOrEmpty() && index > 0) {
                    otpFields[index - 1].requestFocus()
                    otpFields[index - 1].setText("")
                    true
                } else false
            }
        }
    }

    private fun startCountdown() {
        binding.tvResend.isEnabled = false
        countDownTimer?.cancel()
        countDownTimer = object : CountDownTimer(60000, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                binding.tvTimer.text = "Resend in ${millisUntilFinished / 1000}s"
            }
            override fun onFinish() {
                binding.tvTimer.text = ""
                binding.tvResend.isEnabled = true
            }
        }.start()
    }

    private fun verifyOTP() {
        val otp = otpFields.joinToString("") { it.text?.toString() ?: "" }
        if (otp.length < 6) {
            binding.tvError.show()
            binding.tvError.text = "Please enter the complete 6-digit OTP"
            return
        }
        binding.tvError.hide()
        binding.btnVerify.isEnabled = false
        binding.progressBar.show()

        lifecycleScope.launch {
            delay(Constants.MOCK_DELAY_MS)
            // Mock: accept "123456" or any 6-digit OTP
            sessionManager.saveSession(
                token = "mock_token_${System.currentTimeMillis()}",
                parentId = "parent_001",
                name = "Parent User",
                email = "parent@example.com",
                phone = "+91 98765 43210"
            )
            sessionManager.selectedChildId = "student_001"
            binding.progressBar.hide()
            val intent = Intent(this@OTPVerificationActivity, HomeDashboardActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        countDownTimer?.cancel()
    }
}
