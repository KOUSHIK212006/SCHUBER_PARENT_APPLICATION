package com.schuber.parent.common

import android.content.Context
import android.content.SharedPreferences
import com.schuber.parent.common.Constants.KEY_AUTH_TOKEN
import com.schuber.parent.common.Constants.KEY_FCM_TOKEN
import com.schuber.parent.common.Constants.KEY_IS_LOGGED_IN
import com.schuber.parent.common.Constants.KEY_MAP_TYPE
import com.schuber.parent.common.Constants.KEY_NOTIF_BOARDING
import com.schuber.parent.common.Constants.KEY_NOTIF_DELAY
import com.schuber.parent.common.Constants.KEY_NOTIF_DROP
import com.schuber.parent.common.Constants.KEY_NOTIF_EMERGENCY
import com.schuber.parent.common.Constants.KEY_NOTIF_PROMO
import com.schuber.parent.common.Constants.KEY_PARENT_EMAIL
import com.schuber.parent.common.Constants.KEY_PARENT_ID
import com.schuber.parent.common.Constants.KEY_PARENT_NAME
import com.schuber.parent.common.Constants.KEY_PARENT_PHONE
import com.schuber.parent.common.Constants.KEY_SELECTED_CHILD_ID
import com.schuber.parent.common.Constants.PREF_NAME

class SessionManager(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    // ─── Auth ────────────────────────────────────────────
    var isLoggedIn: Boolean
        get() = prefs.getBoolean(KEY_IS_LOGGED_IN, false)
        set(v) = prefs.edit().putBoolean(KEY_IS_LOGGED_IN, v).apply()

    var authToken: String?
        get() = prefs.getString(KEY_AUTH_TOKEN, null)
        set(v) = prefs.edit().putString(KEY_AUTH_TOKEN, v).apply()

    var parentId: String?
        get() = prefs.getString(KEY_PARENT_ID, null)
        set(v) = prefs.edit().putString(KEY_PARENT_ID, v).apply()

    var parentName: String?
        get() = prefs.getString(KEY_PARENT_NAME, null)
        set(v) = prefs.edit().putString(KEY_PARENT_NAME, v).apply()

    var parentEmail: String?
        get() = prefs.getString(KEY_PARENT_EMAIL, null)
        set(v) = prefs.edit().putString(KEY_PARENT_EMAIL, v).apply()

    var parentPhone: String?
        get() = prefs.getString(KEY_PARENT_PHONE, null)
        set(v) = prefs.edit().putString(KEY_PARENT_PHONE, v).apply()

    // ─── Child Selection ─────────────────────────────────
    var selectedChildId: String?
        get() = prefs.getString(KEY_SELECTED_CHILD_ID, null)
        set(v) = prefs.edit().putString(KEY_SELECTED_CHILD_ID, v).apply()

    // ─── Map Preferences ─────────────────────────────────
    var mapType: String
        get() = prefs.getString(KEY_MAP_TYPE, "normal") ?: "normal"
        set(v) = prefs.edit().putString(KEY_MAP_TYPE, v).apply()

    // ─── Notification Preferences ────────────────────────
    var notifBoarding: Boolean
        get() = prefs.getBoolean(KEY_NOTIF_BOARDING, true)
        set(v) = prefs.edit().putBoolean(KEY_NOTIF_BOARDING, v).apply()

    var notifDrop: Boolean
        get() = prefs.getBoolean(KEY_NOTIF_DROP, true)
        set(v) = prefs.edit().putBoolean(KEY_NOTIF_DROP, v).apply()

    var notifDelay: Boolean
        get() = prefs.getBoolean(KEY_NOTIF_DELAY, true)
        set(v) = prefs.edit().putBoolean(KEY_NOTIF_DELAY, v).apply()

    var notifEmergency: Boolean
        get() = prefs.getBoolean(KEY_NOTIF_EMERGENCY, true)
        set(v) = prefs.edit().putBoolean(KEY_NOTIF_EMERGENCY, v).apply()

    var notifPromo: Boolean
        get() = prefs.getBoolean(KEY_NOTIF_PROMO, false)
        set(v) = prefs.edit().putBoolean(KEY_NOTIF_PROMO, v).apply()

    // ─── FCM ─────────────────────────────────────────────
    var fcmToken: String?
        get() = prefs.getString(KEY_FCM_TOKEN, null)
        set(v) = prefs.edit().putString(KEY_FCM_TOKEN, v).apply()

    // ─── Session Helpers ─────────────────────────────────
    fun saveSession(token: String, parentId: String, name: String, email: String, phone: String) {
        prefs.edit()
            .putBoolean(KEY_IS_LOGGED_IN, true)
            .putString(KEY_AUTH_TOKEN, token)
            .putString(KEY_PARENT_ID, parentId)
            .putString(KEY_PARENT_NAME, name)
            .putString(KEY_PARENT_EMAIL, email)
            .putString(KEY_PARENT_PHONE, phone)
            .apply()
    }

    fun clearSession() {
        prefs.edit()
            .remove(KEY_IS_LOGGED_IN)
            .remove(KEY_AUTH_TOKEN)
            .remove(KEY_PARENT_ID)
            .remove(KEY_PARENT_NAME)
            .remove(KEY_PARENT_EMAIL)
            .remove(KEY_PARENT_PHONE)
            .remove(KEY_SELECTED_CHILD_ID)
            .apply()
    }

    fun hasActiveSession(): Boolean = isLoggedIn && authToken != null
}
