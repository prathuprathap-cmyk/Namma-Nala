package com.example.namma_nala

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.button.MaterialButton

class WaterStatusActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_water_status)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }

        val rvFeed = findViewById<RecyclerView>(R.id.rvWaterFeed)
        rvFeed.layoutManager = LinearLayoutManager(this)

        val statusList = listOf(
            WaterStatus("💧", "Village Hebbal", "Water reached today at 10:00 AM — strong flow observed.", "2 hours ago"),
            WaterStatus("✅", "Tail-End Farm — Dasarahalli", "Canal flow is strong, all fields getting water.", "4 hours ago"),
            WaterStatus("💧", "Village Kodigehalli", "Water level rising steadily — expected to reach in 1 hour.", "6 hours ago"),
            WaterStatus("⚠️", "Branch Canal — Yelahanka", "Reduced flow reported. Possible silt blockage upstream.", "Yesterday"),
            WaterStatus("✅", "Village Hegde Nagar", "Water distribution complete for today's cycle.", "Yesterday")
        )

        rvFeed.adapter = WaterStatusAdapter(statusList)

        findViewById<MaterialButton>(R.id.btnUpdateStatus).setOnClickListener {
            Toast.makeText(this, getString(R.string.status_shared), Toast.LENGTH_SHORT).show()
        }
    }

    data class WaterStatus(
        val icon: String,
        val village: String,
        val message: String,
        val timestamp: String
    )

    class WaterStatusAdapter(private val items: List<WaterStatus>) :
        RecyclerView.Adapter<WaterStatusAdapter.ViewHolder>() {

        class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
            val tvIcon: TextView = view.findViewById(R.id.tvStatusIcon)
            val tvVillage: TextView = view.findViewById(R.id.tvVillageName)
            val tvMsg: TextView = view.findViewById(R.id.tvStatusMessage)
            val tvTime: TextView = view.findViewById(R.id.tvTimestamp)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val view = LayoutInflater.from(parent.context)
                .inflate(R.layout.item_water_status, parent, false)
            return ViewHolder(view)
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            val item = items[position]
            holder.tvIcon.text = item.icon
            holder.tvVillage.text = item.village
            holder.tvMsg.text = item.message
            holder.tvTime.text = item.timestamp
        }

        override fun getItemCount() = items.size
    }
}
