package com.timezoneapp

import android.util.Log
import java.util.*

/**
 * 时区工具类
 */
object TimezoneUtils {

    private const val TAG = "TimezoneUtils"

    /**
     * 验证时区ID是否有效
     *
     * TimeZone.getTimeZone() returns GMT for unrecognized IDs rather than throwing,
     * so we validate by checking against the set of known available IDs.
     */
    fun isValidTimezoneId(timezoneId: String): Boolean {
        if (timezoneId.isEmpty()) {
            Log.w(TAG, "isValidTimezoneId: empty timezone ID provided")
            return false
        }
        if (timezoneId.equals("GMT", ignoreCase = true)) {
            Log.d(TAG, "isValidTimezoneId: GMT is treated as invalid (too generic)")
            return false
        }
        val isKnown = TimeZone.getAvailableIDs().contains(timezoneId)
        if (!isKnown) {
            Log.w(TAG, "isValidTimezoneId: '$timezoneId' is not a recognized timezone ID")
        }
        return isKnown
    }

    /**
     * 获取时区的GMT偏移量
     *
     * @return the raw offset in hours, or null if the timezone ID is invalid
     */
    fun getTimezoneOffset(timezoneId: String): Int {
        if (!isValidTimezoneId(timezoneId)) {
            Log.w(TAG, "getTimezoneOffset: invalid timezone '$timezoneId', returning 0")
            return 0
        }
        val timeZone = TimeZone.getTimeZone(timezoneId)
        return timeZone.rawOffset / (1000 * 60 * 60)
    }

    /**
     * 格式化时区显示名称
     *
     * @return formatted display string, or the raw timezoneId if it is unrecognized
     */
    fun formatTimezoneDisplay(timezoneId: String): String {
        if (!isValidTimezoneId(timezoneId)) {
            Log.w(TAG, "formatTimezoneDisplay: invalid timezone '$timezoneId', returning raw ID")
            return timezoneId
        }
        val timeZone = TimeZone.getTimeZone(timezoneId)
        val offset = timeZone.rawOffset / (1000 * 60 * 60)
        val sign = if (offset >= 0) "+" else ""
        return "${timeZone.displayName} (GMT${sign}${offset})"
    }
}
