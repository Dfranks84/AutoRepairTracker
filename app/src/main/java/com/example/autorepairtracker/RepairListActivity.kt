package com.example.autorepairtracker

import android.os.Bundle
import androidx.core.widget.doAfterTextChanged
import android.content.Intent
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

// Dennis Franks Jr.
// Project Implementation Part 2
// December 5, 2026
class RepairListActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_repair_list)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.ime())
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }
        findViewById<Button>(R.id.btnAddRepair).setOnClickListener {
            startActivity(Intent(this, AddRepairActivity::class.java))
        }
        findViewById<EditText>(R.id.edtSearch).doAfterTextChanged { showRepairs() }
        findViewById<TextView>(R.id.txtFooter).setOnClickListener { finish() }
    }
    override fun onResume() {
        super.onResume()
        showRepairs()
    }

    private fun showRepairs() {
        val query = findViewById<EditText>(R.id.edtSearch).text.toString().trim()
        val list = findViewById<LinearLayout>(R.id.repairRows)
        list.removeAllViews()
        val repairs = RepairStore(this).all().filter {
            "${it.vehicle} ${it.status}".contains(query, ignoreCase = true)
        }
        if (repairs.isEmpty()) {
            list.addView(TextView(this).apply { text = "No matching repairs"; setTextColor(0xFF20384F.toInt()) })
        }
        repairs.forEach { repair ->
            val row = layoutInflater.inflate(R.layout.repair_row, list, false)
            row.findViewById<TextView>(R.id.rowVehicle).text = repair.vehicle
            row.findViewById<TextView>(R.id.rowStatus).text = "${repair.status} • ${repair.findings.ifBlank { "No findings" }}"
            row.setOnClickListener {
                startActivity(Intent(this, RepairDetailsActivity::class.java).putExtra("repairId", repair.id))
            }
            list.addView(row)
        }
    }
}
