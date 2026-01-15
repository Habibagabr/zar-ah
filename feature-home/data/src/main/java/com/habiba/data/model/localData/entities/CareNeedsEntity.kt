package com.habiba.data.model.localData.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "care_needs")
data class CareNeedsEntity(
    @PrimaryKey val plantId: String,
    val humidityMin: Int, val humidityMax: Int, val humidityUnit: String,
    val tempMin: Int, val tempMax: Int, val tempUnit: String,
    val waterAmountMl: Int, val waterUnit: String, val waterFrequencyDays: Int,
    val fertFrequencyDays: Int, val fertAmount: String, val fertType: String
)
