package com.habiba.data.model.localData.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "how_to_plant")
data class HowToPlantEntity(
    @PrimaryKey val plantId: String ,
    val watering: String,
    val light: String,
    val pruning: String,
    val fertilization: String
)
