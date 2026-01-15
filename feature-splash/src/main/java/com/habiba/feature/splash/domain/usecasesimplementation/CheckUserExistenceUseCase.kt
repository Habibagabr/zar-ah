package com.habiba.feature.splash.domain.usecasesimplementation

import com.habiba.domain.repository.SessionManagerRepositoryInterface
import com.habiba.feature.splash.domain.usecasesinterface.ICheckUserExistenceUseCase
import javax.inject.Inject

class CheckUserExistenceUseCase  @Inject constructor(
    val repository : SessionManagerRepositoryInterface
) : ICheckUserExistenceUseCase {
    override operator fun invoke(): Boolean {
        val id = repository.checkUserSession()
        return id.isNotEmpty() // true , user is logged in , false user is not logged in
    }

}