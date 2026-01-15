package com.habiba.domain.usecaseImplementation

import com.habiba.domain.model.CaringData
import com.habiba.domain.repository.IUserRepository
import com.habiba.domain.usecaseInterface.IAddNewCaringItem

class AddNewCaringItem(
    private val repository: IUserRepository
): IAddNewCaringItem{
    override suspend fun invoke(caring: CaringData) {
        repository.insertPlantCaring(caring)

    }
}