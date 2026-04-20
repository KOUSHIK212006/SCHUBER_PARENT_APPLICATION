package com.schuber.parent.common

object Constants {
    // API
    const val BASE_URL = "https://api.schuber.app/v1/"
    const val MOCK_DELAY_MS = 800L

    // SharedPreferences
    const val PREF_NAME = "SchuberParentPrefs"
    const val KEY_AUTH_TOKEN = "auth_token"
    const val KEY_PARENT_ID = "parent_id"
    const val KEY_PARENT_NAME = "parent_name"
    const val KEY_PARENT_EMAIL = "parent_email"
    const val KEY_PARENT_PHONE = "parent_phone"
    const val KEY_SELECTED_CHILD_ID = "selected_child_id"
    const val KEY_MAP_TYPE = "map_type"
    const val KEY_NOTIF_BOARDING = "notif_boarding"
    const val KEY_NOTIF_DROP = "notif_drop"
    const val KEY_NOTIF_DELAY = "notif_delay"
    const val KEY_NOTIF_EMERGENCY = "notif_emergency"
    const val KEY_NOTIF_PROMO = "notif_promo"
    const val KEY_FCM_TOKEN = "fcm_token"
    const val KEY_IS_LOGGED_IN = "is_logged_in"

    // Intent Extras
    const val EXTRA_STUDENT = "extra_student"
    const val EXTRA_STUDENT_ID = "extra_student_id"
    const val EXTRA_DRIVER_ID = "extra_driver_id"
    const val EXTRA_PHONE_NUMBER = "extra_phone_number"
    const val EXTRA_NOTIFICATION_ID = "extra_notification_id"
    const val EXTRA_IS_EDIT_MODE = "extra_is_edit_mode"
    const val EXTRA_SOS_ALERT = "extra_sos_alert"
    const val EXTRA_FROM_SOS = "extra_from_sos"

    // Request Codes
    const val REQUEST_ADD_STUDENT = 1001
    const val REQUEST_EDIT_STUDENT = 1002
    const val REQUEST_LOCATION_PERMISSION = 1003
    const val REQUEST_CAMERA_PERMISSION = 1004
    const val REQUEST_STORAGE_PERMISSION = 1005
    const val REQUEST_CALL_PERMISSION = 1006
    const val REQUEST_PICK_IMAGE = 1007
    const val REQUEST_CAPTURE_IMAGE = 1008

    // Notification Channels
    const val CHANNEL_ID_BOARDING = "channel_boarding"
    const val CHANNEL_ID_EMERGENCY = "channel_emergency"
    const val CHANNEL_ID_GENERAL = "channel_general"

    // Map
    const val MAP_ZOOM_DEFAULT = 15f
    const val LOCATION_UPDATE_INTERVAL = 5000L // 5 seconds

    // Colors (as strings for dynamic use)
    const val COLOR_PRIMARY = "#FF9800"
    const val COLOR_BACKGROUND = "#0D1117"
    const val COLOR_CARD = "#1A2E2E"
    const val COLOR_SUCCESS = "#4CAF50"
    const val COLOR_ERROR = "#FF5252"

    // Mock Data
    const val MOCK_DRIVER_NAME = "Rajesh Kumar"
    const val MOCK_DRIVER_PHONE = "+91 98765 43210"
    const val MOCK_VEHICLE_NUMBER = "KA 01 AB 1234"
    const val MOCK_ROUTE_NAME = "Route 7 - Koramangala to DPS"

    // SOS
    const val SOS_NOTIFICATION_ID = 9999
    const val SOS_CHANNEL_ID = "channel_sos"
}
