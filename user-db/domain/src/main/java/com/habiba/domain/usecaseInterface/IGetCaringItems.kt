package com.habiba.domain.usecaseInterface

import com.habiba.domain.model.CaringData

interface IGetCaringItems {
    suspend operator fun invoke(
        userId: String
    ):List<CaringData>
}