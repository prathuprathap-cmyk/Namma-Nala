package com.example.namma_nala

import android.graphics.Color
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.CircleOptions
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions
import com.google.android.gms.maps.model.PolylineOptions
import com.google.android.material.appbar.MaterialToolbar

class CanalMapActivity : AppCompatActivity(), OnMapReadyCallback {

    private lateinit var mMap: GoogleMap

    // Simulated canal path (Bangalore area)
    private val canalPath = listOf(
        LatLng(12.9716, 77.5946),  // Hebbal start
        LatLng(12.9780, 77.6010),
        LatLng(12.9850, 77.6070),
        LatLng(12.9920, 77.6140),
        LatLng(13.0010, 77.6220),
        LatLng(13.0100, 77.6300),
        LatLng(13.0180, 77.6380)   // End
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_canal_map)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }

        val mapFragment = supportFragmentManager
            .findFragmentById(R.id.map) as SupportMapFragment
        mapFragment.getMapAsync(this)
    }

    override fun onMapReady(googleMap: GoogleMap) {
        mMap = googleMap

        // Style map controls
        mMap.uiSettings.isZoomControlsEnabled = true
        mMap.uiSettings.isCompassEnabled = true
        mMap.uiSettings.isMyLocationButtonEnabled = false

        // Draw main canal in teal
        mMap.addPolyline(
            PolylineOptions()
                .addAll(canalPath)
                .width(14f)
                .color(Color.parseColor("#0D5C73"))
                .geodesic(true)
                .jointType(com.google.android.gms.maps.model.JointType.ROUND)
        )

        // Start marker (head works / inlet)
        mMap.addMarker(
            MarkerOptions()
                .position(canalPath.first())
                .title("Head Works — Canal Inlet")
                .snippet("Km 0 · Flow: 3.2 m³/s")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_AZURE))
        )

        // End marker (tail end)
        mMap.addMarker(
            MarkerOptions()
                .position(canalPath.last())
                .title("Tail End — Village Dasarahalli")
                .snippet("Km 12.5 · Status: Normal")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_GREEN))
        )

        // Simulated incident markers
        val incidentPoint = LatLng(12.9850, 77.6070)
        mMap.addMarker(
            MarkerOptions()
                .position(incidentPoint)
                .title("⚠️ Reported Leak — Km 4.2")
                .snippet("Reported 2h ago · Under review")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_RED))
        )

        // Highlight incident area
        mMap.addCircle(
            CircleOptions()
                .center(incidentPoint)
                .radius(150.0)
                .strokeColor(Color.parseColor("#C0392B"))
                .fillColor(Color.parseColor("#33C0392B"))
                .strokeWidth(3f)
        )

        val siltPoint = LatLng(13.0010, 77.6220)
        mMap.addMarker(
            MarkerOptions()
                .position(siltPoint)
                .title("⚠️ Silt Alert — Km 8.7")
                .snippet("Moderate silt · Last updated 10m ago")
                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_ORANGE))
        )

        // Move camera to canal start
        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(canalPath[2], 13f))
    }
}
