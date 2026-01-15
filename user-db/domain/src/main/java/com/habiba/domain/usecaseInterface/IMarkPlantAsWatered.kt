package com.habiba.domain.usecaseInterface

interface IMarkPlantAsWatered {
    suspend operator fun invoke(
        userId: String,
        plantId: String,
        newDate: Long
    )

}