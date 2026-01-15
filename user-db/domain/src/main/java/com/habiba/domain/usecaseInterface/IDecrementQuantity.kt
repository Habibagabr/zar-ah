package com.habiba.domain.usecaseInterface

interface IDecrementQuantity {
    suspend operator fun invoke(
        userId: String,
        plantId: String,
        newQuantity: Int
    )
}