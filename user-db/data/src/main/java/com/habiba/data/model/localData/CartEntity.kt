package com.habiba.data.model.localData

import androidx.room.Entity

@Entity(
    tableName = "cart",
    primaryKeys = ["userId", "plantId"]
)
data class CartEntity(
    val userId: String,
    val plantId: String,
    val plantName: String,
    val plantImage: String,
    val unitPrice: Double,
    val quantity: Int
) {
    val totalPrice: Double
        get() = unitPrice * quantity
}
