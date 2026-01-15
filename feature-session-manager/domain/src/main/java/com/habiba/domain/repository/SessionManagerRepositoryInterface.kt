package com.habiba.domain.repository

import android.content.SharedPreferences

interface SessionManagerRepositoryInterface {
    fun createSharedPreferences(): SharedPreferences
    fun checkUserSession(): String // if there is a value in the id return it else return empty
    fun createSession(userId:String?=null): String  // sign up returning id get its data from db
    fun deleteSession() // log out
}