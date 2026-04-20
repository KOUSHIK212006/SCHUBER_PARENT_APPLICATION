package com.schuber.parent.common.extensions

import android.animation.ObjectAnimator
import android.content.Context
import android.view.View
import android.view.animation.DecelerateInterpolator
import android.widget.ImageView
import android.widget.Toast
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.google.android.material.snackbar.Snackbar
import com.schuber.parent.R

fun View.show() { visibility = View.VISIBLE }
fun View.hide() { visibility = View.GONE }
fun View.invisible() { visibility = View.INVISIBLE }

fun View.showSnackbar(
    message: String,
    duration: Int = Snackbar.LENGTH_SHORT,
    action: String? = null,
    actionCallback: (() -> Unit)? = null
) {
    val snack = Snackbar.make(this, message, duration)
    if (action != null && actionCallback != null) {
        snack.setAction(action) { actionCallback() }
    }
    snack.show()
}

fun Context.toast(message: String, duration: Int = Toast.LENGTH_SHORT) {
    Toast.makeText(this, message, duration).show()
}

fun View.animateFadeIn(duration: Long = 300) {
    alpha = 0f
    visibility = View.VISIBLE
    animate().alpha(1f).setDuration(duration).start()
}

fun View.animatePulse() {
    val scaleX = ObjectAnimator.ofFloat(this, "scaleX", 1f, 1.1f, 1f)
    val scaleY = ObjectAnimator.ofFloat(this, "scaleY", 1f, 1.1f, 1f)
    scaleX.duration = 600
    scaleY.duration = 600
    scaleX.interpolator = DecelerateInterpolator()
    scaleY.interpolator = DecelerateInterpolator()
    scaleX.start()
    scaleY.start()
}

fun ImageView.loadCircleImage(url: String?, placeholder: Int = R.drawable.ic_person_placeholder) {
    Glide.with(this)
        .load(url)
        .apply(RequestOptions.circleCropTransform())
        .placeholder(placeholder)
        .error(placeholder)
        .into(this)
}

fun ImageView.loadImage(url: String?, placeholder: Int = R.drawable.ic_person_placeholder) {
    Glide.with(this)
        .load(url)
        .placeholder(placeholder)
        .error(placeholder)
        .into(this)
}
