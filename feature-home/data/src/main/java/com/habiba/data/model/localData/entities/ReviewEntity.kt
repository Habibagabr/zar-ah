package com.habiba.data.model.localData.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(
    tableName = "reviews",
    primaryKeys = ["plantId", "reviewId"]
)
data class ReviewEntity(
    val plantId: String,
    val reviewId: String,
    val userName: String,
    val rating: Double,
    val comment: String,
    val date: String
)
