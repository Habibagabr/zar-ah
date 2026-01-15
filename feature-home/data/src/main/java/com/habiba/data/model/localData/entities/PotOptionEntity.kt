package com.habiba.data.model.localData.entities

import androidx.room.Entity

@Entity(
    tableName = "pot_options",
    primaryKeys = ["productId", "potId"]
)
data class PotOptionEntity(
    val productId: String,
    val potId: String,
    val colorId: String,
    val colorHex: String,
    val image: String
)
