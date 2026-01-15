package com.habiba.data.repository.local

import com.habiba.data.dataSource.local.IUserDataServices
import com.habiba.data.mapper.DataToDomainMapper.toDomain
import com.habiba.data.mapper.DomainToDataMapper.toData
import com.habiba.domain.model.CaringData
import com.habiba.domain.model.CartData
import com.habiba.domain.model.UserData
import com.habiba.domain.repository.IUserRepository
import javax.inject.Inject

class UserRepositoryImplementation @Inject constructor(
    private val dao: IUserDataServices
) : IUserRepository {

    // add from domain to data
    override suspend fun addNewUser(user: UserData) {
        dao.addNewUser(user.toData(user))
    }

    // get from data to domain
    override suspend fun getUserById(userId: String): UserData? {
        return dao.getUserById(userId)?.toDomain()

    }

    // get from domain to data " string so no need to map"
    override suspend fun updatePassword(id: String, newPassword: String) {
        dao.updatePassword(id, newPassword)
    }

    override suspend fun checkIfUserExist(userEmail: String?): Boolean {
        return dao.checkIfUserExist(userEmail)
    }

    override suspend fun updateUserImage(userId: String, userImage: String) {
        return dao.updateUserImage(userId, userImage)
    }

    override suspend fun updateUserName(userId: String, userName: String) {
        return dao.updateUserName(userId, userName)
    }
    override suspend fun checkIfUserExist(
        userEmail: String,
        userPassword: String
    ): Boolean {
        return dao.checkIfUserExist(userEmail, userPassword)
    }

    override suspend fun getUserByEmail(userEmail: String): String? {
        return dao.getUserByEmail(userEmail)
    }

    //////////////////////////////////////////////////////////

    // add from domain to data
    override suspend fun insertNewPlantToCart(cart: CartData) {
        dao.insertNewPlantToCart(cart.toData(cart))

    }

    // get from data to domain
    override suspend fun getCartItems(userId: String): List<CartData> {
        return dao.getCartItems(userId).map { it.toDomain() }
    }

    // no need to map from domain to data
    override suspend fun clearCart(userId: String) {
        dao.clearCart(userId)
    }


    // no need to map from domain to data
    override suspend fun deleteCartItem(userId: String, plantId: String) {
        dao.deleteCartItem(userId, plantId)
    }

    // no need to map from domain to data
    override suspend fun incrementQuantity(
        userId: String,
        plantId: String,
        newQuantity: Int
    ) {
        dao.incrementQuantity(userId, plantId, newQuantity)
    }

    override suspend fun decrementQuantity(
        userId: String,
        plantId: String,
        newQuantity: Int
    ) {
        dao.decrementQuantity(userId, plantId, newQuantity)
    }

    //////////////////////////////////////////////////////////////////////////

    // add from domain to data
    override suspend fun insertPlantCaring(caring: CaringData) {
        dao.insertPlantCaring(caring.toData(caring))

    }

    // get from data to domain
    override suspend fun getPlantCaring(userId: String): List<CaringData> {
        return dao.getPlantCaring(userId).map { it.toDomain() }
    }

    override suspend fun clearPlantCaring(userId: String) {
        dao.clearPlantCaring(userId)
    }

    override suspend fun deletePlantCaring(userId: String, plantId: String) {
        dao.deletePlantCaring(userId, plantId)
    }

    override suspend fun updateWateringPlant(
        userId: String,
        plantId: String,
        newDate: Long
    ) {
        dao.updateWateringPlant(userId, plantId, newDate)

    }

}