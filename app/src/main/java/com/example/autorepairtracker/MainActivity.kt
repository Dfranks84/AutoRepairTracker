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
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val bars =
                insets.getInsets(WindowInsetsCompat.Type.systemBars() or WindowInsetsCompat.Type.ime())
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }
        findViewById<Button>(R.id.btnAddRepair).setOnClickListener {
            startActivity(Intent(this, AddRepairActivity::class.java))
        }
        findViewById<Button>(R.id.btnViewRepairList).setOnClickListener {
            startActivity(Intent(this, RepairListActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        val records = RepairStore(this).all()
        val statuses = resources.getStringArray(R.array.job_statuses)
        val counts = intArrayOf(R.id.txtPending, R.id.txtProgress, R.id.txtCompleted)
        val examples =
            intArrayOf(R.id.txtPendingExample, R.id.txtProgressExample, R.id.txtCompletedExample)
        statuses.forEachIndexed { index, status ->
            val jobs = records.filter { it.status == status }
            findViewById<TextView>(counts[index]).text =
                "$status • ${jobs.size} ${if (jobs.size == 1) "job" else "jobs"}"
            findViewById<TextView>(examples[index]).text =
                jobs.lastOrNull()?.vehicle ?: "No repairs"
        }
    }
}
