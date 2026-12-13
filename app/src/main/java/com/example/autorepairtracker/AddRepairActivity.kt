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
class AddRepairActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_add_repair)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val bars =
                insets.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.ime())
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }
        val store = RepairStore(this)
        val repairId = intent.getStringExtra("repairId")
        val existing = store.find(repairId)
        if (repairId != null && existing == null) {
            finish(); return
        }
        val year = findViewById<EditText>(R.id.edtYear)
        val make = findViewById<EditText>(R.id.edtMake)
        val model = findViewById<EditText>(R.id.edtModel)
        val mileage = findViewById<EditText>(R.id.edtMileage)
        val dtc = findViewById<EditText>(R.id.edtDtc)
        val findings = findViewById<EditText>(R.id.edtFindings)
        val notes = findViewById<EditText>(R.id.edtNotes)
        val status = findViewById<Spinner>(R.id.spnStatus)
        if (existing != null && savedInstanceState == null) {
            year.setText(existing.year); make.setText(existing.make)
            model.setText(existing.model); mileage.setText(existing.mileage)
            dtc.setText(existing.dtc); findings.setText(existing.findings)
            notes.setText(existing.notes)
            status.setSelection(
                resources.getStringArray(R.array.job_statuses).indexOf(existing.status)
                    .coerceAtLeast(0)
            )
        }
        if (existing != null) findViewById<TextView>(R.id.txtScreenTitle).text = "Edit Repair"
        findViewById<Button>(R.id.btnSaveRepair).setOnClickListener {
            val y = year.text.toString().trim().toIntOrNull()
            if (y == null || y !in 1886..2100) {
                year.error = "Enter a valid year"; return@setOnClickListener
            }
            if (make.text.isBlank()) {
                make.error = "Enter make"; return@setOnClickListener
            }
            if (model.text.isBlank()) {
                model.error = "Enter model"; return@setOnClickListener
            }
            if (mileage.text.toString().toLongOrNull()?.let { it >= 0 } != true) {
                mileage.error = "Enter valid mileage"; return@setOnClickListener
            }
            val repair = Repair(
                year = year.text.toString().trim(), make = make.text.toString().trim(),
                model = model.text.toString().trim(), mileage = mileage.text.toString().trim(),
                dtc = dtc.text.toString().trim(), findings = findings.text.toString().trim(),
                notes = notes.text.toString().trim(), status = status.selectedItem.toString()
            )
            store.save(if (existing == null) repair else repair.copy(id = existing.id))
            Toast.makeText(this, "Repair saved", Toast.LENGTH_SHORT).show()
            finish()
        }
        findViewById<TextView>(R.id.txtFooter).setOnClickListener { finish() }
    }

}
