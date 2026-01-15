package com.habiba.domain.usecasesImplementation

import com.habiba.domain.repository.SessionManagerRepositoryInterface
import com.habiba.domain.usecasesInterface.ICreateUserSession

class CreateUserSessionImplementation(
    private val sessionManagerRepository: SessionManagerRepositoryInterface
): ICreateUserSession {
    override fun invoke(
        userId: String?
    ): String {
        return sessionManagerRepository.createSession(
            userId
        )

    }
}