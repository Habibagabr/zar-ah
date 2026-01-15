package com.habiba.ui.userProfile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.habiba.domain.usecaseImplementation.UpdateUserName
import com.habiba.domain.usecaseInterface.IGetUser
import com.habiba.domain.usecaseInterface.IUpdateUserName
import com.habiba.domain.usecaseInterface.IUpdateUserPassword
import com.habiba.domain.usecasesInterface.GetUserSharedPreferenceInterface
import com.habiba.domain.usecasesInterface.IDeleteSession
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserProfileViewModel@Inject constructor(
    private val getUserDataUseCase: IGetUser,
    private val getUserId : GetUserSharedPreferenceInterface,
    private val updateUserName: IUpdateUserName,
    private val updatePassword: IUpdateUserPassword,
    private val deleteUserSharedPreference: IDeleteSession
): ViewModel() {
    private val _state = MutableStateFlow(UserProfileState())
    val state: StateFlow<UserProfileState> = _state


    fun onEvent(event: UserProfileEvent) {
        when(event){
            UserProfileEvent.LoadUserData -> {
                viewModelScope.launch {
                    val user = getUserDataUseCase(getUserId())
                    _state.value = _state.value.copy(
                        userData = user,
                        userName = user?.userName ?: ""
                    )
                }
            }

            is UserProfileEvent.UserNameChange -> {
                viewModelScope.launch {
                    _state.value = _state.value.copy(
                        userName = event.newValue
                    )
                }
            }

            is UserProfileEvent.UserNameUpdated -> {
                viewModelScope.launch {
                    updateUserName(
                        _state.value.userData?.userId ?: "",
                        event.newName
                    )
                    _state.value = _state.value.copy(
                        userData = _state.value.userData?.copy(
                            userName = event.newName
                        )
                    )
                }
            }

            is UserProfileEvent.PasswordChange ->{
                viewModelScope.launch {
                    _state.value = _state.value.copy(
                        userData = _state.value.userData?.copy(
                            password = event.newPassword
                        )
                    )
                }


            }

            is UserProfileEvent.PasswordUpdated ->{
                viewModelScope.launch {
                    updatePassword(
                        _state.value.userData?.userId ?: "",
                        event.newPassword
                    )
                }

            }

            UserProfileEvent.LogOut -> {
                viewModelScope.launch {
                    deleteUserSharedPreference()
                }
            }
        }
        }

    init{
        onEvent(UserProfileEvent.LoadUserData)
    }



}