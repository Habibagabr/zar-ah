package com.habiba.ui.userProfile

import com.habiba.domain.model.UserData

data class UserProfileState(
    val userData: UserData ? = null,
    val userName: String = "",
    val password: String = ""
)

sealed class UserProfileEvent {
    object LoadUserData : UserProfileEvent()
    data class UserNameChange(val newValue: String) : UserProfileEvent()
    data class UserNameUpdated(val newName: String) : UserProfileEvent()
    data class PasswordChange(val newPassword: String) : UserProfileEvent()
    data class PasswordUpdated(val newPassword: String) : UserProfileEvent()
    data object LogOut : UserProfileEvent()


}

