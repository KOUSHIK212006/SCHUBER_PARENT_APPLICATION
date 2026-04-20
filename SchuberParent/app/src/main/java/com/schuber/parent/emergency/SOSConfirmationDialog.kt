package com.schuber.parent.emergency

import android.app.Dialog
import android.os.Bundle
import android.os.CountDownTimer
import androidx.fragment.app.DialogFragment
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import com.schuber.parent.R

class SOSConfirmationDialog : DialogFragment() {

    var onConfirmed: (() -> Unit)? = null
    private var countdownTimer: CountDownTimer? = null

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        val view = layoutInflater.inflate(R.layout.dialog_sos_confirmation, null)
        val tvCountdown = view.findViewById<android.widget.TextView>(R.id.tvCountdown)

        val dialog = MaterialAlertDialogBuilder(requireContext())
            .setView(view)
            .setPositiveButton("SEND SOS NOW") { _, _ ->
                countdownTimer?.cancel()
                onConfirmed?.invoke()
            }
            .setNegativeButton("Cancel") { _, _ -> countdownTimer?.cancel() }
            .create()

        // Auto-dismiss after 10s if no action
        countdownTimer = object : CountDownTimer(10000, 1000) {
            override fun onTick(ms: Long) { tvCountdown?.text = "Auto-cancel in ${ms/1000}s" }
            override fun onFinish() { dialog.dismiss() }
        }.start()

        return dialog
    }

    override fun onDestroyView() { super.onDestroyView(); countdownTimer?.cancel() }

    companion object {
        fun newInstance() = SOSConfirmationDialog()
    }
}
