package com.example.autorepairtracker

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import java.util.UUID

// Dennis Franks Jr. - Project Implementation Part 2
// Local storage for repair records.
data class Repair(
    val id: String = UUID.randomUUID().toString(),
    val year: String, val make: String, val model: String,
    val mileage: String, val dtc: String, val findings: String,
    val notes: String, val status: String
) {
    val vehicle: String get() = "$year $make $model"
}

class RepairStore(context: Context) {
    private val prefs = context.getSharedPreferences("repairs", Context.MODE_PRIVATE)

    fun all(): List<Repair> {
        val array = JSONArray(prefs.getString("records", "[]") ?: "[]")
        return (0 until array.length()).map { index ->
            val item = array.getJSONObject(index)
            Repair(item.getString("id"), item.getString("year"),
                item.getString("make"), item.getString("model"),
                item.getString("mileage"), item.getString("dtc"),
                item.getString("findings"), item.getString("notes"),
                item.getString("status"))
        }
    }

    fun find(id: String?): Repair? = all().find { it.id == id }

    fun save(repair: Repair) {
        val records = all().toMutableList()
        val index = records.indexOfFirst { it.id == repair.id }
        if (index == -1) records.add(repair) else records[index] = repair
        val array = JSONArray()
        records.forEach { item ->
            array.put(JSONObject().apply {
                put("id", item.id); put("year", item.year)
                put("make", item.make); put("model", item.model)
                put("mileage", item.mileage); put("dtc", item.dtc)
                put("findings", item.findings); put("notes", item.notes)
                put("status", item.status)
            })
        }
        prefs.edit().putString("records", array.toString()).apply()
    }
}
