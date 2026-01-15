package com.habiba.data.mapper

import com.habiba.data.model.localData.CaringEntity
import com.habiba.data.model.localData.CartEntity
import com.habiba.data.model.localData.UserEntity
import com.habiba.domain.model.CaringData
import com.habiba.domain.model.CartData
import com.habiba.domain.model.UserData

object DomainToDataMapper {

     fun UserData.toData(
         user: UserData
     ): UserEntity{
         return UserEntity(
             userId = user.userId,
             userName = user.userName,
             email = user.email,
             password = user.password,
             lastLoginAt = user.lastLoginAt,
             createdAt = user.createdAt,
             loginBefore= user.loginBefore,
             userImage = user.userImage
         )

     }

    fun CartData.toData(
        cart: CartData
    ): CartEntity{
        return CartEntity(
            userId = cart.userId,
            plantId = cart.plantId,
            plantName = cart.plantName,
            plantImage = cart.plantImage,
            quantity = cart.quantity,
            unitPrice = cart.unitPrice
        )

    }

    fun CaringData.toData(
        caring: CaringData
    ): CaringEntity {
        return CaringEntity(
            userId = caring.userId,
            plantId = caring.plantId,
            plantName= caring.plantName,
            plantImage = caring.plantImage,
            wateringAmount= caring.wateringAmount,
            wateringFrequencyDays = caring.wateringFrequencyDays,
            lastWateredDate = caring.lastWateredDate,
            wateringUnit = caring.wateringUnit,
            fertUnit = caring.fertUnit,
            fertAmount = caring.fertAmount,
            fertFrequencyDays = caring.fertFrequencyDays,
            humidity = caring.humidity,
        )


    }



}