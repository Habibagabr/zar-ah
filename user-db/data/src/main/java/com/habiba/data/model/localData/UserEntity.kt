package com.habiba.data.model.localData

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey val userId: String="1",
    val email: String,
    val password: String,
    val userName: String,
    val loginBefore: Boolean = false,
    val userImage: String? = null,

    // may be i won't use them
    val createdAt: Long = System.currentTimeMillis(),
    val lastLoginAt: Long? = null
)

