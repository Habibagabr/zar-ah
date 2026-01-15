package com.habiba.data.dataSource.local

import com.habiba.data.model.localData.CaringEntity
import com.habiba.data.model.localData.CartEntity
import com.habiba.data.model.localData.UserEntity

interface IUserDataServices {
    suspend fun addNewUser(user: UserEntity)
    suspend fun getUserById(userId: String): UserEntity?
    suspend fun updatePassword(id: String, newPassword: String)
    suspend fun checkIfUserExist(userEmail: String?): Boolean
    suspend fun updateUserImage(userId: String, userImage: String)
    suspend fun updateUserName(userId: String, userName: String)
    suspend fun checkIfUserExist(userEmail: String, userPassword: String): Boolean
    suspend fun getUserByEmail(userEmail: String): String?


    suspend fun insertNewPlantToCart(cartItem: CartEntity)
    suspend fun getCartItems(userId: String): List<CartEntity>
    suspend fun clearCart(userId: String)
    suspend fun deleteCartItem(userId: String, plantId: String)
    suspend fun incrementQuantity(userId: String, plantId: String, newQuantity: Int)
    suspend fun decrementQuantity(userId: String, plantId: String, newQuantity: Int)

    suspend fun insertPlantCaring(caring: CaringEntity)
    suspend fun getPlantCaring(userId: String): List<CaringEntity>
    suspend fun clearPlantCaring(userId: String)
    suspend fun deletePlantCaring(userId: String, plantId: String)
    suspend fun updateWateringPlant(userId: String, plantId: String, newDate: Long)


}