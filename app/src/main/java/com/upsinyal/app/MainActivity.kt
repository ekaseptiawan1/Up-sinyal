package com.upsinyal.app

import android.Manifest
import android.app.Activity
import android.content.Context
import android.content.pm.PackageManager
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.net.wifi.WifiManager
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.graphics.Typeface
import android.view.Gravity

class MainActivity : Activity() {
    private lateinit var info: TextView
    private val requestCode = 71

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(28, 36, 28, 24)
            gravity = Gravity.CENTER_HORIZONTAL
        }
        val title = TextView(this).apply {
            text = "UP SINYAL"
            textSize = 28f
            typeface = Typeface.DEFAULT_BOLD
        }
        val subtitle = TextView(this).apply {
            text = "Pantau kualitas koneksi Wi-Fi kamu"
            textSize = 15f
            setPadding(0, 8, 0, 24)
        }
        info = TextView(this).apply {
            textSize = 18f
            setPadding(0, 16, 0, 24)
        }
        val refresh = Button(this).apply {
            text = "PERBARUI INFORMASI"
            setOnClickListener { refreshInfo() }
        }
        val tips = TextView(this).apply {
            textSize = 15f
            setPadding(0, 24, 0, 0)
            text = "TIPS MENINGKATKAN KUALITAS WI-FI\n\n• Dekatkan perangkat ke router.\n• Hindari tembok tebal dan benda logam.\n• Coba pindah ke pita 2,4 GHz jika jauh dari router.\n• Gunakan 5 GHz jika dekat router dan butuh kecepatan lebih tinggi.\n• Restart router jika koneksi bermasalah."
        }
        root.addView(title)
        root.addView(subtitle)
        root.addView(info)
        root.addView(refresh)
        root.addView(tips)
        setContentView(root)
        requestNeededPermission()
        refreshInfo()
    }

    private fun requestNeededPermission() {
        if (Build.VERSION.SDK_INT >= 33) {
            if (checkSelfPermission(Manifest.permission.NEARBY_WIFI_DEVICES) != PackageManager.PERMISSION_GRANTED) {
                requestPermissions(arrayOf(Manifest.permission.NEARBY_WIFI_DEVICES), requestCode)
            }
        } else if (Build.VERSION.SDK_INT >= 29 &&
            checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(arrayOf(Manifest.permission.ACCESS_FINE_LOCATION), requestCode)
        }
    }

    @Suppress("DEPRECATION")
    private fun refreshInfo() {
        val cm = getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val network = cm.activeNetwork
        val caps = cm.getNetworkCapabilities(network)
        val connected = caps?.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) == true
        if (!connected) {
            info.text = "Status: Tidak terhubung ke Wi-Fi\n\nHubungkan perangkat ke jaringan Wi-Fi, lalu tekan Perbarui Informasi."
            return
        }

        val wm = applicationContext.getSystemService(Context.WIFI_SERVICE) as WifiManager
        val wifi = wm.connectionInfo
        val rssi = wifi.rssi
        val level = when {
            rssi >= -50 -> "Sangat kuat"
            rssi >= -60 -> "Kuat"
            rssi >= -70 -> "Cukup"
            rssi >= -80 -> "Lemah"
            else -> "Sangat lemah"
        }
        val frequency = if (wifi.frequency > 0) "${wifi.frequency} MHz" else "Tidak tersedia"
        val speed = if (wifi.linkSpeed > 0) "${wifi.linkSpeed} Mbps" else "Tidak tersedia"
        info.text = "Status: Terhubung ke Wi-Fi\n\nKekuatan sinyal: $level\nRSSI: $rssi dBm\nFrekuensi: $frequency\nLink speed: $speed\n\nCatatan: nilai ini adalah pembacaan perangkat dan dapat berbeda dari kecepatan internet sebenarnya."
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == this.requestCode) refreshInfo()
    }
}
