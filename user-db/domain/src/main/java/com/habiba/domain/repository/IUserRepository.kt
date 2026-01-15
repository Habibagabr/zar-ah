package com.habiba.domain.repository

import com.habiba.domain.model.CaringData
import com.habiba.domain.model.CartData
import com.habiba.domain.model.UserData

interface IUserRepository {

    suspend fun addNewUser(user: UserData)
    suspend fun getUserById(userId: String): UserData?
    suspend fun updatePassword(id: String, newPassword: String)
    suspend fun checkIfUserExist(userEmail: String?): Boolean
    suspend fun updateUserImage(userId: String, userImage: String)
    suspend fun updateUserName(userId: String, userName: String)
    suspend fun checkIfUserExist(userEmail: String, userPassword: String): Boolean
    suspend fun getUserByEmail(userEmail: String): String?

    suspend fun insertNewPlantToCart(cart: CartData)
    suspend fun getCartItems(userId: String): List<CartData>
    suspend fun clearCart(userId: String)
    suspend fun deleteCartItem(userId: String, plantId: String)
    suspend fun incrementQuantity(userId: String, plantId: String, newQuantity: Int)
    suspend fun decrementQuantity(userId: String, plantId: String, newQuantity: Int)

    suspend fun insertPlantCaring(caring: CaringData)
    suspend fun getPlantCaring(userId: String): List<CaringData>
    suspend fun clearPlantCaring(userId: String)
    suspend fun deletePlantCaring(userId: String, plantId: String)
    suspend fun updateWateringPlant(userId: String, plantId: String, newDate: Long)


}