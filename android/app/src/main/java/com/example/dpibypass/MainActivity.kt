package com.example.dpibypass

import android.content.Intent
import android.net.VpnService
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var isRunning = false
    private lateinit var toggleButton: Button
    private val VPN_REQUEST_CODE = 100

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        toggleButton = Button(this).apply {
            text = "اتصال"
            textSize = 20f
            setPadding(64, 32, 64, 32)
            setOnClickListener {
                if (!isRunning) {
                    val intent = VpnService.prepare(this@MainActivity)
                    if (intent != null) {
                        startActivityForResult(intent, VPN_REQUEST_CODE)
                    } else {
                        startVpnService()
                    }
                } else {
                    stopService(Intent(this@MainActivity, DpiVpnService::class.java).apply {
                        action = "STOP"
                    })
                    text = "اتصال"
                    isRunning = false
                }
            }
        }

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            addView(toggleButton)
        }

        setContentView(layout)
    }

    private fun startVpnService() {
        startService(Intent(this, DpiVpnService::class.java))
        toggleButton.text = "قطع اتصال"
        isRunning = true
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == VPN_REQUEST_CODE && resultCode == RESULT_OK) {
            startVpnService()
        }
    }
}
