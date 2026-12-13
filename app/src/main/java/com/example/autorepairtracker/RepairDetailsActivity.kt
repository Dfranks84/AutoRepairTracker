package com.example.autorepairtracker

import android.os.Bundle

import android.content.Intent
import android.widget.*
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

// Dennis Franks Jr.
// Project Implementation Part 2
// December 5, 2026
class RepairDetailsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_repair_details)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val bars =
                insets.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.ime())
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }
        findViewById<Button>(R.id.btnEditRepair).setOnClickListener {
            startActivity(
                Intent(this, AddRepairActivity::class.java).putExtra(
                    "repairId",
                    intent.getStringExtra("repairId")
                )
            )
        }
        findViewById<Button>(R.id.btnSaveStatus).setOnClickListener {
            val store = RepairStore(this)
            val repair = store.find(intent.getStringExtra("repairId")) ?: return@setOnClickListener
            store.save(repair.copy(status = findViewById<Spinner>(R.id.spnStatus).selectedItem.toString()))
            Toast.makeText(this, "Status saved", Toast.LENGTH_SHORT).show()
            finish()
        }
        findViewById<TextView>(R.id.txtFooter).setOnClickListener { finish() }
    }

    override fun onResume() {
        super.onResume()
        val repair = RepairStore(this).find(intent.getStringExtra("repairId"))
        if (repair == null) {
            finish(); return
        }
        findViewById<TextView>(R.id.txtVehicleValue).text =
            "${repair.vehicle} • ${repair.mileage} mi"
        findViewById<TextView>(R.id.txtDtcValue).text = repair.dtc.ifBlank { "None" }
        findViewById<TextView>(R.id.txtFindingsValue).text = repair.findings.ifBlank { "None" }
        findViewById<TextView>(R.id.txtNotesValue).text = repair.notes.ifBlank { "None" }
        findViewById<Spinner>(R.id.spnStatus).setSelection(
            resources.getStringArray(R.array.job_statuses).indexOf(repair.status).coerceAtLeast(0)
        )
    }
}
