package com.safeguard.parentalcontrol.appblocker

import android.app.admin.DevicePolicyManager
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.widget.Toast

class AppLimitManager(private val context: Context) {

    private val devicePolicyManager =
        context.getSystemService(Context.DEVICE_POLICY_SERVICE) as? DevicePolicyManager

    private val whitelistedPackages = mutableSetOf(
        "com.safeguard.parentalcontrol",
        "com.android.settings",
        "com.google.android.dialer"
    )

    fun isAppAllowed(packageName: String): Boolean {
        return whitelistedPackages.contains(packageName)
    }

    fun addAppToWhitelist(packageName: String) {
        whitelistedPackages.add(packageName)
    }

    fun removeAppFromWhitelist(packageName: String) {
        whitelistedPackages.remove(packageName)
    }

    fun getWhitelistedApps(): List<String> = whitelistedPackages.toList()

    class PackageReceiver : BroadcastReceiver() {
        override fun onReceive(context: Context, intent: Intent) {
            if (intent.action == Intent.ACTION_PACKAGE_ADDED) {
                val pkgName = intent.data?.schemeSpecificPart
                Toast.makeText(
                    context,
                    "New App Installed: $pkgName. Pending parental approval.",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }
}
