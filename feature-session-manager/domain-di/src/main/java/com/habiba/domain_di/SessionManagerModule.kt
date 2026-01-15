package com.habiba.domain_di

import android.content.Context
import com.habiba.data.repositoryImplementation.SessionManagerRepositoryImplementation
import com.habiba.domain.repository.SessionManagerRepositoryInterface
import com.habiba.domain.usecasesImplementation.CreateUserSessionImplementation
import com.habiba.domain.usecasesImplementation.DeleteUserSession
import com.habiba.domain.usecasesImplementation.GetUserSharedPreference
import com.habiba.domain.usecasesInterface.GetUserSharedPreferenceInterface
import com.habiba.domain.usecasesInterface.ICreateUserSession
import com.habiba.domain.usecasesInterface.IDeleteSession
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)

object SessionManagerModule {

    @Provides
    @Singleton
    fun provideDeleteUserSession(
        sessionManagerRepository: SessionManagerRepositoryInterface
    ): IDeleteSession {
        return DeleteUserSession(
            sessionManagerRepository
        )
    }

    @Provides
    @Singleton
    fun provideSessionManagerRepository(
        @ApplicationContext context: Context
    ): SessionManagerRepositoryInterface {
        return SessionManagerRepositoryImplementation(context)
    }

    @Provides
    @Singleton
    fun provideGetUserSharedPreference(
        sessionManagerRepository: SessionManagerRepositoryInterface
    ): GetUserSharedPreferenceInterface {
        return GetUserSharedPreference(
            sessionManagerRepository
        )
    }

    @Provides
    @Singleton
    fun provideCreateUserSession(
        sessionManagerRepository: SessionManagerRepositoryInterface
    ): ICreateUserSession {
        return CreateUserSessionImplementation(
            sessionManagerRepository
        )

    }


}