package com.habiba.data.model.localData.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "plants")
data class PlantEntity(
    @PrimaryKey val plantId: String,
    val generalPlantId: String,
    val name: String,
    val image: String,
    val thumbnail: String,
    val description: String,
    val categoryId: String,
    val categoryName: String,
    val popular: Boolean,
    val randomNoteId: String,
    val randomFact: String,
    val randomImage: String,
    val randomWikiLink: String,

)
