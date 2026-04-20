package com.schuber.parent.common

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.widget.FrameLayout
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.schuber.parent.R
import com.schuber.parent.emergency.EmergencyScreenActivity
import com.schuber.parent.emergency.SOSConfirmationDialog

/**
 * BaseActivity: every Activity in the app must extend this.
 * Injects a persistent SOS FloatingActionButton above all content.
 */
abstract class BaseActivity : AppCompatActivity() {

    lateinit var sessionManager: SessionManager
    private var sosFab: FloatingActionButton? = null

    // Subclasses provide their layout resource
    abstract fun getLayoutResId(): Int

    // Called after setContentView in subclass scope
    abstract fun initViews()
    abstract fun setupObservers()
    abstract fun setupListeners()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        sessionManager = SessionManager(this)
        setContentView(getLayoutResId())
        injectSOSFab()
        initViews()
        setupObservers()
        setupListeners()
    }

    // ─── SOS FAB Injection ───────────────────────────────
    private fun injectSOSFab() {
        if (shouldShowSOSFab()) {
            val root = window.decorView.findViewById<View>(android.R.id.content)
                as? FrameLayout ?: return

            sosFab = FloatingActionButton(this).apply {
                size = FloatingActionButton.SIZE_MINI
                setImageResource(R.drawable.ic_sos)
                backgroundTintList = android.content.res.ColorStateList.valueOf(
                    android.graphics.Color.parseColor("#FF5252")
                )
                contentDescription = "SOS Emergency"
                elevation = 12f
                val margin = resources.getDimensionPixelSize(R.dimen.sos_fab_margin)
                val params = FrameLayout.LayoutParams(
                    FrameLayout.LayoutParams.WRAP_CONTENT,
                    FrameLayout.LayoutParams.WRAP_CONTENT
                ).apply {
                    gravity = android.view.Gravity.BOTTOM or android.view.Gravity.END
                    setMargins(margin, margin, margin, margin + 80)
                }
                layoutParams = params
                setOnClickListener { showSOSDialog() }
            }
            root.addView(sosFab)
        }
    }

    private fun showSOSDialog() {
        SOSConfirmationDialog.newInstance().apply {
            onConfirmed = {
                val intent = Intent(this@BaseActivity, EmergencyScreenActivity::class.java)
                intent.putExtra(Constants.EXTRA_FROM_SOS, true)
                startActivity(intent)
            }
        }.show(supportFragmentManager, "sos_dialog")
    }

    // Override in EmergencyScreenActivity to hide duplicate FAB
    open fun shouldShowSOSFab(): Boolean = true

    // ─── Permission Helpers ──────────────────────────────
    fun hasPermission(permission: String): Boolean =
        ContextCompat.checkSelfPermission(this, permission) == PackageManager.PERMISSION_GRANTED

    fun hasCallPermission() = hasPermission(Manifest.permission.CALL_PHONE)
    fun hasLocationPermission() = hasPermission(Manifest.permission.ACCESS_FINE_LOCATION)
    fun hasCameraPermission() = hasPermission(Manifest.permission.CAMERA)

    // ─── Session Guard ───────────────────────────────────
    fun requireLogin(): Boolean {
        if (!sessionManager.hasActiveSession()) {
            redirectToLogin()
            return false
        }
        return true
    }

    fun redirectToLogin() {
        sessionManager.clearSession()
        val intent = Intent(this, com.schuber.parent.auth.LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }

    fun logout() {
        sessionManager.clearSession()
        redirectToLogin()
    }
}
