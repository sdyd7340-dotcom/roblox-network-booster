
package com.example.robloxnetworkbooster

import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.graphics.Color
import android.view.Gravity
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
            setBackgroundColor(Color.rgb(18, 22, 35))
        }

        val title = TextView(this).apply {
            text = "ROBLOX NETWORK BOOSTER"
            textSize = 25f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val status = TextView(this).apply {
            text = "Wi-Fi diagnostics"
            textSize = 18f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        val button = Button(this).apply {
            text = "Проверить соединение"
            setOnClickListener {
                val info = NetworkDiagnostics.getInfo(this@MainActivity)

                status.text = """
                    Wi-Fi: ${if (info.wifiEnabled) "Включён" else "Выключен"}
                    Скорость соединения: ${info.linkSpeedMbps} Mbps
                    Частота: ${info.frequencyMHz} MHz
                    Сигнал: ${info.rssi} dBm
                """.trimIndent()
            }
        }

        layout.addView(title)
        layout.addView(status)
        layout.addView(button)

        setContentView(layout)
    }
}
