package com.safeguard.parentalcontrol.screentime

import android.app.usage.UsageStats
import android.app.usage.UsageStatsManager
import android.content.Context
import java.util.Calendar

class ScreenTimeManager(private val context: Context) {

    private val usageStatsManager =
        context.getSystemService(Context.USAGE_STATS_SERVICE) as? UsageStatsManager

    fun getDailyAppUsage(): List<UsageStats> {
        val calendar = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        val startTime = calendar.timeInMillis
        val endTime = System.currentTimeMillis()

        return usageStatsManager?.queryUsageStats(
            UsageStatsManager.INTERVAL_DAILY,
            startTime,
            endTime
        ) ?: emptyList()
    }

    fun isDailyLimitExceeded(allowedMinutes: Long): Boolean {
        val stats = getDailyAppUsage()
        val totalUsageMillis = stats.sumOf { it.totalTimeInForeground }
        val totalUsageMinutes = totalUsageMillis / (1000 * 60)
        return totalUsageMinutes >= allowedMinutes
    }

    fun checkScheduleStatus(): String {
        val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
        return when (hour) {
            in 8..15 -> "School Mode Active"
            in 21..23, in 0..6 -> "Bedtime Schedule Active"
            else -> "Leisure Schedule Active"
        }
    }
}
