package com.habiba.data.model.localData.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "shops")
data class ShopEntity(
    @PrimaryKey val shopId: String,
    val name: String,
    val googleMapsUrl: String,
    val lat: Double?,
    val lng: Double?,
    val phoneNumber: String?,
    val email: String?
)
