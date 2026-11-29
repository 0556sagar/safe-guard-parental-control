package com.safeguard.parentalcontrol.battery

import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.BatteryManager
import android.util.Log
import androidx.work.Worker
import androidx.work.WorkerParameters

class BatteryMonitorWorker(
    private val context: Context,
    workerParams: WorkerParameters
) : Worker(context, workerParams) {

    override fun doWork(): Result {
        val batteryIntent = context.registerReceiver(
            null,
            IntentFilter(Intent.ACTION_BATTERY_CHANGED)
        )

        val level = batteryIntent?.getIntExtra(BatteryManager.EXTRA_LEVEL, -1) ?: -1
        val scale = batteryIntent?.getIntExtra(BatteryManager.EXTRA_SCALE, -1) ?: -1
        val batteryPct = if (level >= 0 && scale > 0) {
            (level / scale.toFloat() * 100).toInt()
        } else {
            -1
        }

        Log.d("BatteryMonitorWorker", "Current Battery Percentage: $batteryPct%")

        if (batteryPct in 1..15) {
            triggerLowBatteryReminder(batteryPct)
        }

        return Result.success()
    }

    private fun triggerLowBatteryReminder(batteryPct: Int) {
        Log.w("BatteryMonitorWorker", "Low Battery Reminder Triggered: $batteryPct%")
    }
}
