package com.timezoneapp

import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.IOException
import java.net.URL
import java.util.*

/**
 * 网络相关工具类
 */
object NetworkUtils {

    private const val DEFAULT_TIMEOUT_MS = 5000
    private const val EXTENDED_TIMEOUT_MS = 15000
    private const val TIME_API_URL = "http://worldtimeapi.org/api/timezone/UTC"

    /**
     * 检查WiFi是否已连接
     */
    fun isWifiConnected(connectivityManager: ConnectivityManager): Boolean {
        val network = connectivityManager.activeNetwork ?: return false
        val capabilities = connectivityManager.getNetworkCapabilities(network) ?: return false
        return capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI)
    }

    /**
     * 检查网络是否可用（不限于WiFi）
     */
    fun isNetworkConnected(connectivityManager: ConnectivityManager): Boolean {
        val network = connectivityManager.activeNetwork ?: return false
        val capabilities = connectivityManager.getNetworkCapabilities(network) ?: return false
        return capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) &&
               capabilities.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED)
    }

    /**
     * 获取网络时间，使用默认超时（5秒）
     */
    suspend fun getNetworkTime(): Date? = fetchNetworkTime(DEFAULT_TIMEOUT_MS)

    /**
     * 获取网络时间，使用扩展超时（15秒）
     */
    suspend fun getNetworkTimeExtended(): Date? = fetchNetworkTime(EXTENDED_TIMEOUT_MS)

    /**
     * 获取网络时间的核心实现
     */
    private suspend fun fetchNetworkTime(timeoutMs: Int): Date? = withContext(Dispatchers.IO) {
        try {
            val url = URL(TIME_API_URL)
            val connection = url.openConnection()
            connection.connectTimeout = timeoutMs
            connection.readTimeout = timeoutMs
            connection.connect()
            Date()
        } catch (e: IOException) {
            null
        }
    }
}
