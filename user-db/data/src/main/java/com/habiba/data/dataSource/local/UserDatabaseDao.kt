package com.habiba.data.dataSource.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.habiba.data.model.localData.CaringEntity
import com.habiba.data.model.localData.CartEntity
import com.habiba.data.model.localData.UserEntity

//update :
// if the item found , remove and put this one
// else , no thing happens

// insert : no conflict
// if the item found --> crash
// else , insert it

// upsert = insert(onConflict = OnConflictStrategy.REPLACE)

// query(update) --> update a specific field not all


@Dao
interface UserDatabaseDao{
    // user authentications :

    // new user
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: UserEntity)

    // old user
    @Query("SELECT * FROM users WHERE userId = :userId")
    suspend fun getUserById(userId: String): UserEntity?

    // update password
    @Query("UPDATE users SET password = :newPassword WHERE userId = :id")
    suspend fun updatePassword(id: String, newPassword: String)

    @Query ("SELECT EXISTS (SELECT 1 FROM users WHERE email = :userEmail)")
    suspend fun checkIfUserExist(userEmail: String?): Boolean

    @Query("UPDATE users set userImage = :userImage WHERE userId = :userId")
    suspend fun updateUserImage(userId: String, userImage: String)

    @Query("UPDATE users set userName = :userName WHERE userId = :userId")
    suspend fun updateUserName(userId: String, userName: String)

    @Query("SELECT EXISTS (SELECT 1 FROM users WHERE email = :userEmail AND password = :userPassword)")
    suspend fun checkIfUserExist(userEmail: String, userPassword: String): Boolean

    @Query("SELECT userId FROM users WHERE email = :userEmail")
    suspend fun getUserByEmail(userEmail: String): String?

    //////////////////////////////////////////////////////////////////////////////

    // user cart :
    //insert new item
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCart(cart: CartEntity)

    //get all items
    @Query("SELECT * FROM cart WHERE userId = :userId")
    suspend fun getCartItems(userId: String="1"): List<CartEntity>

    //clear all items
    @Query("DELETE FROM cart WHERE userId = :userId")
    suspend fun clearCart(userId: String)


    // delete one item
    @Query("DELETE FROM cart WHERE userId = :userId AND plantId = :plantId")
    suspend fun deleteCartItem(userId: String, plantId: String)

    // update quantity
    @Query("UPDATE cart SET quantity = quantity + :newQuantity WHERE userId = :userId AND plantId = :plantId")
    suspend fun incrementQuantity(userId: String, plantId: String, newQuantity: Int)

    @Query("UPDATE cart SET quantity = quantity - :newQuantity WHERE userId = :userId AND plantId = :plantId")
    suspend fun decrementQuantity(userId: String, plantId: String, newQuantity: Int)


    ////////////////////////////////////////////////////////////////////////
    // caring entity :
    //insert new item
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPlantCaring(caring: CaringEntity)

    //get all items
    @Query("SELECT * FROM caring_system WHERE userId = :userId")
    suspend fun getPlantCaring(userId: String): List<CaringEntity>

    //clear all items
    @Query("DELETE FROM caring_system WHERE userId = :userId")
    suspend fun clearPlantCaring(userId: String)

    // delete one item
    @Query("DELETE FROM caring_system WHERE userId = :userId AND plantId = :plantId")
    suspend fun deletePlantCaring(userId: String, plantId: String)

    // update day
    @Query("UPDATE caring_system SET lastWateredDate = :newDate WHERE userId = :userId AND plantId = :plantId")
    suspend fun updateWateringPlant(userId: String, plantId: String, newDate: Long)

}