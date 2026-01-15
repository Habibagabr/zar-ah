package com.habiba.data.repositoryImplementation

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit
import com.habiba.domain.repository.SessionManagerRepositoryInterface
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import java.util.UUID

class SessionManagerRepositoryImplementation @Inject constructor(
    @param:ApplicationContext private val context: Context
) : SessionManagerRepositoryInterface {

    override fun createSharedPreferences(): SharedPreferences {
        return context.getSharedPreferences("session", Context.MODE_PRIVATE)
    }

    //if empty return empty else return id
    override fun checkUserSession(): String {
        val sharedPreferences = createSharedPreferences()
        return sharedPreferences.getString("id", "") ?: ""
    }

    override fun createSession(
        userId:String?
    ): String {
        val sharedPreferences = createSharedPreferences()
        if (userId != null) {
            sharedPreferences.edit { putString("id", userId) }
        }
        else {
            val id = UUID.randomUUID().toString()
            sharedPreferences.edit { putString("id", id) }

        }
        return checkUserSession()
    }

    override fun deleteSession() {
        val sharedPreferences = createSharedPreferences()
        sharedPreferences.edit { remove("id") }
    }
}
