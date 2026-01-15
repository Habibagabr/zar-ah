package com.habiba.domain.model

data class UserData(
    val userId: String,
    val email: String,
    val password: String,
    val userName: String,
    val loginBefore: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
    val lastLoginAt: Long? = null,
    val userImage: String? = null
)
