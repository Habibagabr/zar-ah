package com.habiba.domain.model

data class CartData (
    val userId: String="1",
    val plantId: String,
    val plantName: String,
    val plantImage: String,
    val unitPrice: Double,
    var quantity: Int

)
