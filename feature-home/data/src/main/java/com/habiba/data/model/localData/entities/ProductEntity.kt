package com.habiba.data.model.localData.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
data class ProductEntity(
    @PrimaryKey val productId: String,
    val plantId: String?,
    val shopId: String?,
    val priceValue: Double?,
    val priceCurrency: String?,
    val distanceKm: Double?=0.0

)

