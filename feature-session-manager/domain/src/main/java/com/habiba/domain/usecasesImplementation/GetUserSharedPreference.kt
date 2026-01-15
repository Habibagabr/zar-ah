package com.habiba.domain.usecasesImplementation

import com.habiba.domain.repository.SessionManagerRepositoryInterface
import com.habiba.domain.usecasesInterface.GetUserSharedPreferenceInterface

class GetUserSharedPreference(
    private val sessionManagerRepositoryInterface: SessionManagerRepositoryInterface
): GetUserSharedPreferenceInterface {
    override fun invoke(): String {
        return sessionManagerRepositoryInterface.checkUserSession()
    }
}

