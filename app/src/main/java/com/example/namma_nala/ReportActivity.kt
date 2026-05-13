package com.example.namma_nala

import android.Manifest
import android.content.pm.PackageManager
import android.location.Geocoder
import android.location.Location
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.card.MaterialCardView
import com.google.android.material.textfield.TextInputEditText
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import java.util.Locale

class ReportActivity : AppCompatActivity() {

    private lateinit var fusedLocationClient: FusedLocationProviderClient
    private lateinit var txtLocation: TextView
    private var photoAttached = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_report)

        // Setup toolbar back navigation
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }

        txtLocation = findViewById(R.id.txtLocation)
        val etDescription = findViewById<TextInputEditText>(R.id.etDescription)
        val btnCapture = findViewById<Button>(R.id.btnCapture)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)
        val cardPhoto = findViewById<MaterialCardView>(R.id.cardPhoto)

        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)
        fetchLocation()

        // Photo capture (simulation)
        val attachPhoto = {
            photoAttached = true
            btnCapture.text = getString(R.string.photo_attached)
            Toast.makeText(this, "Photo captured successfully!", Toast.LENGTH_SHORT).show()
        }

        btnCapture.setOnClickListener { attachPhoto() }
        cardPhoto.setOnClickListener { attachPhoto() }

        btnSubmit.setOnClickListener {
            val description = etDescription.text?.toString()?.trim()

            if (description.isNullOrEmpty()) {
                Toast.makeText(this, getString(R.string.report_error_desc), Toast.LENGTH_SHORT).show()
                etDescription.requestFocus()
                return@setOnClickListener
            }

            // Simulate submission
            Toast.makeText(this, getString(R.string.report_success), Toast.LENGTH_LONG).show()
            finish()
        }
    }

    private fun fetchLocation() {
        if (ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(Manifest.permission.ACCESS_FINE_LOCATION),
                100
            )
            return
        }

        fusedLocationClient.lastLocation.addOnSuccessListener { location: Location? ->
            if (location != null) {
                val lat = String.format("%.4f", location.latitude)
                val lon = String.format("%.4f", location.longitude)

                // Try reverse geocode for nearest village
                try {
                    val geocoder = Geocoder(this, Locale.getDefault())
                    val addresses = geocoder.getFromLocation(location.latitude, location.longitude, 1)
                    val locality = addresses?.firstOrNull()?.locality ?: "Hebbal Checkpost"
                    txtLocation.text = "📍 $locality\nLat: $lat  ·  Lon: $lon"
                } catch (e: Exception) {
                    txtLocation.text = "📍 Hebbal Checkpost (Nearest)\nLat: $lat  ·  Lon: $lon"
                }
            } else {
                txtLocation.text = "📍 Hebbal Checkpost (Simulated)\nLat: 12.9716  ·  Lon: 77.5946"
            }
        }.addOnFailureListener {
            txtLocation.text = "⚠️ Unable to fetch location. Please enable GPS."
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == 100 && grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
            fetchLocation()
        } else {
            txtLocation.text = "📍 Hebbal Checkpost (Simulated)\nLat: 12.9716  ·  Lon: 77.5946"
        }
    }
}
