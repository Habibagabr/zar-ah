package com.habiba.domain.usecaseInterface

interface IDeleteCartItems {
    suspend operator fun invoke(
        userId: String,
    )

}