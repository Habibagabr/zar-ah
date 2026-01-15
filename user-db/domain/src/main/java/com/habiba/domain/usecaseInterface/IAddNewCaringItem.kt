package com.habiba.domain.usecaseInterface

import com.habiba.domain.model.CaringData

interface IAddNewCaringItem {
    suspend  operator fun invoke(
        caring: CaringData
    )
}