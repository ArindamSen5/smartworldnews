package com.smartworldnews

import android.content.Context
import android.content.SharedPreferences

// Simplified Billing manager placeholder. Implement BillingClient flow in production.
class BillingManager(private val context: Context) {
    private val prefs: SharedPreferences = context.getSharedPreferences("swprefs", Context.MODE_PRIVATE)
    fun isSubscribed(): Boolean = prefs.getBoolean("subscribed", false)
    fun setSubscribed(value: Boolean) = prefs.edit().putBoolean("subscribed", value).apply()
}
