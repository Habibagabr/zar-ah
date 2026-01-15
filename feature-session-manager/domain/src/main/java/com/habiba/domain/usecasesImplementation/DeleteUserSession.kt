package com.habiba.domain.usecasesImplementation

import com.habiba.domain.repository.SessionManagerRepositoryInterface
import com.habiba.domain.usecasesInterface.IDeleteSession

class DeleteUserSession(
    private val sessionManagerRepository: SessionManagerRepositoryInterface
): IDeleteSession {
    override suspend fun invoke() {
        sessionManagerRepository.deleteSession()

    }

}