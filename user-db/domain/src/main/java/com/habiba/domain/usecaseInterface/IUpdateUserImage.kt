package com.habiba.domain.usecaseInterface

interface IUpdateUserImage {
    suspend operator fun invoke(
        userId: String,
        userImage: String
    )

}