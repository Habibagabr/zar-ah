package com.habiba.data.mapper

import com.habiba.data.model.localData.CaringEntity
import com.habiba.data.model.localData.CartEntity
import com.habiba.data.model.localData.UserEntity
import com.habiba.domain.model.CaringData
import com.habiba.domain.model.CartData
import com.habiba.domain.model.UserData

object DataToDomainMapper {
    fun UserEntity.toDomain(): UserData{
        return UserData(
            userId = userId,
            userName = userName,
            email = email,
            password = password,
            lastLoginAt = lastLoginAt,
            createdAt = createdAt,
            loginBefore = loginBefore,
            userImage = userImage
        )

    }
    fun CartEntity.toDomain(): CartData{
        return CartData(
            userId = userId,
            plantId = plantId,
            plantName = plantName,
            plantImage = plantImage,
            quantity = quantity,
            unitPrice = unitPrice
        )
    }

    fun CaringEntity.toDomain(): CaringData{
        return CaringData(
            userId = userId,
            plantId = plantId,
            plantName= plantName,
            plantImage = plantImage,
            wateringAmount= wateringAmount,
            wateringFrequencyDays = wateringFrequencyDays,
            lastWateredDate = lastWateredDate,
            wateringUnit = wateringUnit,
            fertUnit = fertUnit,
            fertAmount = fertAmount,
            fertFrequencyDays = fertFrequencyDays,
            humidity = humidity,

        )
    }
}