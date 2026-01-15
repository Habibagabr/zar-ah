package com.habiba.domain.usecaseImplementation

import com.habiba.domain.repository.IUserRepository
import com.habiba.domain.usecaseInterface.IMarkPlantAsWatered

class MarkPlantAsWatered(
    val repository: IUserRepository
): IMarkPlantAsWatered {
    override suspend fun invoke(
        userId: String,
        plantId: String,
        newDate: Long
    ) {
        repository.updateWateringPlant(userId, plantId, newDate)

    }
}