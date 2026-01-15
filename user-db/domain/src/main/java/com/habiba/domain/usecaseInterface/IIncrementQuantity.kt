package com.habiba.domain.usecaseInterface

interface IIncrementQuantity {
    suspend operator fun invoke(
        userId: String,
        plantId: String,
        newQuantity: Int
    )

}