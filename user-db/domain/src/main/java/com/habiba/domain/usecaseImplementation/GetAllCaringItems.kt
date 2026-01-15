package com.habiba.domain.usecaseImplementation

import com.habiba.domain.model.CaringData
import com.habiba.domain.repository.IUserRepository
import com.habiba.domain.usecaseInterface.IGetCaringItems

class GetAllCaringItems(
    val repository: IUserRepository
): IGetCaringItems {
    override suspend fun invoke(userId: String): List<CaringData> {
        return repository.getPlantCaring(userId)
    }

}