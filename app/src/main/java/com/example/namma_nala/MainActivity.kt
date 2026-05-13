package com.example.namma_nala

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        setupClickListeners()
    }

    private fun setupClickListeners() {
        val btnReport = findViewById<View>(R.id.btnReport)
        val btnWater = findViewById<View>(R.id.btnWater)
        val btnMaintenance = findViewById<View>(R.id.btnMaintenance)
        val btnSilt = findViewById<View>(R.id.btnSilt)
        val btnMap = findViewById<View>(R.id.btnMap)

        btnReport.setOnClickListener {
            it.animate().scaleX(0.95f).scaleY(0.95f).setDuration(80).withEndAction {
                it.animate().scaleX(1f).scaleY(1f).setDuration(80).start()
            }.start()
            startActivity(Intent(this, ReportActivity::class.java))
        }

        btnWater.setOnClickListener {
            it.animate().scaleX(0.95f).scaleY(0.95f).setDuration(80).withEndAction {
                it.animate().scaleX(1f).scaleY(1f).setDuration(80).start()
            }.start()
            startActivity(Intent(this, WaterStatusActivity::class.java))
        }

        btnMaintenance.setOnClickListener {
            it.animate().scaleX(0.95f).scaleY(0.95f).setDuration(80).withEndAction {
                it.animate().scaleX(1f).scaleY(1f).setDuration(80).start()
            }.start()
            startActivity(Intent(this, MaintenanceActivity::class.java))
        }

        btnSilt.setOnClickListener {
            it.animate().scaleX(0.95f).scaleY(0.95f).setDuration(80).withEndAction {
                it.animate().scaleX(1f).scaleY(1f).setDuration(80).start()
            }.start()
            startActivity(Intent(this, SiltAlertActivity::class.java))
        }

        btnMap.setOnClickListener {
            it.animate().scaleX(0.97f).scaleY(0.97f).setDuration(80).withEndAction {
                it.animate().scaleX(1f).scaleY(1f).setDuration(80).start()
            }.start()
            startActivity(Intent(this, CanalMapActivity::class.java))
        }
    }
}
