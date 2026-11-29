package com.example.robloxnetworkbooster

import android.content.Context
import android.net.wifi.WifiManager
import android.os.Build
import android.content.Context.WIFI_SERVICE

data class NetworkInfo(
    val wifiEnabled: Boolean,
    val linkSpeedMbps: Int,
    val frequencyMHz: Int,
    val rssi: Int
)

object NetworkDiagnostics {

    fun getInfo(context: Context): NetworkInfo {
        val wifi = context.applicationContext
            .getSystemService(WIFI_SERVICE) as WifiManager

        val enabled = wifi.isWifiEnabled
        val info = wifi.connectionInfo

        return NetworkInfo(
            wifiEnabled = enabled,
            linkSpeedMbps = info.linkSpeed,
            frequencyMHz = if (Build.VERSION.SDK_INT >= 21)
                info.frequency else 0,
            rssi = info.rssi
        )
    }
}
