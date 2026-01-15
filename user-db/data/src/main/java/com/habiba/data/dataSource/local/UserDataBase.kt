package com.habiba.data.dataSource.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.habiba.data.model.localData.CaringEntity
import com.habiba.data.model.localData.CartEntity
import com.habiba.data.model.localData.UserEntity

@Database(
    entities = [
        UserEntity::class,
        CartEntity::class,
        CaringEntity::class,
    ],
    version = 6,
    exportSchema = false
)

abstract class UserDataBase : RoomDatabase() {
    abstract fun userDao(): UserDatabaseDao
}
