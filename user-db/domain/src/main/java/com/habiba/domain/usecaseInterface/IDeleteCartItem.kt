package com.habiba.domain.usecaseInterface

interface IDeleteCartItem {
    suspend operator fun invoke(userId: String, plantId: String)

}