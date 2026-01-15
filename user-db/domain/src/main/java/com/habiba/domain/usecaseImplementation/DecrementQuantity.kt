package com.habiba.domain.usecaseImplementation

import com.habiba.domain.repository.IUserRepository
import com.habiba.domain.usecaseInterface.IDecrementQuantity

class DecrementQuantity(
    val repository: IUserRepository
): IDecrementQuantity {
    override suspend fun invoke(
        userId: String,
        plantId: String,
        newQuantity: Int
    ) {
        repository.decrementQuantity(userId, plantId, newQuantity)
    }

}