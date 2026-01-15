package com.habiba.domain.usecaseImplementation

import com.habiba.domain.repository.IUserRepository
import com.habiba.domain.usecaseInterface.IIncrementQuantity

class IncrementQuantity(
    val repository: IUserRepository
) : IIncrementQuantity {
    override suspend fun invoke(
        userId: String,
        plantId: String,
        newQuantity: Int
    ) {
        repository.incrementQuantity(userId, plantId, newQuantity)

    }

}