package com.habiba.data.model.localData

import androidx.room.Entity

@Entity(
    tableName = "caring_system",
    primaryKeys = ["userId", "plantId"]
)
data class CaringEntity(
    val userId: String,
    val plantId: String,
    val plantName: String,
    val plantImage: String,

    // Watering
    val wateringAmount: Int,
    val wateringUnit: String,
    val wateringFrequencyDays: Int,
    val lastWateredDate: Long? = null,

    // Fertilization (optional)
    val fertAmount: String? = null,
    val fertFrequencyDays: Int? = null,
    val fertUnit: String? = null,

    // Optional for UI
    val humidity: String? = null
) {

    // Calculates the next watering date based on lastWateredDate.
     // If lastWateredDate is null (first time), use current time as base.

    val nextWateringDate: Long
        get() {
            val base = lastWateredDate ?: System.currentTimeMillis()
            return base + (wateringFrequencyDays * 24 * 60 * 60 * 1000L) // days → ms
        }
}
