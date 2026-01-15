package com.habiba.data.dataSource.local

import android.util.Log
import com.habiba.data.model.localData.CaringEntity
import com.habiba.data.model.localData.CartEntity
import com.habiba.data.model.localData.UserEntity
import javax.inject.Inject


class UserDataServices @Inject constructor(
    private val userDao: UserDatabaseDao
): IUserDataServices{
    override suspend fun addNewUser(user: UserEntity) {
        Log.d("useradded","user add id : ${user.userId}")
        userDao.insertUser(user)
    }

    override suspend fun getUserById(userId: String): UserEntity? {
       return  userDao.getUserById(userId)
    }

    override suspend fun updatePassword(id: String, newPassword: String) {
        userDao.updatePassword(id, newPassword)

    }
    override suspend fun checkIfUserExist(userEmail: String?): Boolean {
        return userDao.checkIfUserExist(userEmail)
    }

    override suspend fun updateUserImage(userId: String, userImage: String) {
        userDao.updateUserImage(userId, userImage)
    }

    override suspend fun updateUserName(userId: String, userName: String) {
        userDao.updateUserName(userId, userName)
    }

    override suspend fun checkIfUserExist(
        userEmail: String,
        userPassword: String
    ): Boolean {
        return userDao.checkIfUserExist(userEmail, userPassword)
    }

    override suspend fun getUserByEmail(userEmail: String): String? {
        return userDao.getUserByEmail(userEmail)
    }

    override suspend fun insertNewPlantToCart(cartItem: CartEntity) {
        userDao.insertCart(cartItem)

    }

    override suspend fun getCartItems(userId: String): List<CartEntity> {
        return userDao.getCartItems(userId)
    }

    override suspend fun clearCart(userId: String) {
        userDao.clearCart(userId)
    }

    override suspend fun deleteCartItem(userId: String, plantId: String) {
        userDao.deleteCartItem(userId, plantId)
    }

    override suspend fun incrementQuantity(
        userId: String,
        plantId: String,
        newQuantity: Int
    ) {
        userDao.incrementQuantity(userId, plantId, newQuantity)
    }

    override suspend fun decrementQuantity(
        userId: String,
        plantId: String,
        newQuantity: Int
    ) {
        userDao.decrementQuantity(userId, plantId, newQuantity)
    }

    override suspend fun insertPlantCaring(caring: CaringEntity) {
        userDao.insertPlantCaring(caring)
    }

    override suspend fun getPlantCaring(userId: String): List<CaringEntity> {
        return userDao.getPlantCaring(userId)
    }

    override suspend fun clearPlantCaring(userId: String) {
        userDao.clearPlantCaring(userId)
    }

    override suspend fun deletePlantCaring(userId: String, plantId: String) {
        userDao.deletePlantCaring(userId, plantId)

    }

    override suspend fun updateWateringPlant(
        userId: String,
        plantId: String,
        newDate: Long
    ) {
        userDao.updateWateringPlant(userId, plantId, newDate)

    }

}