package com.habiba.feature.splash.di

import android.content.Context
import com.habiba.data.repositoryImplementation.SessionManagerRepositoryImplementation
import com.habiba.domain.repository.SessionManagerRepositoryInterface
import com.habiba.feature.splash.domain.usecasesimplementation.CheckUserExistenceUseCase
import com.habiba.feature.splash.domain.usecasesinterface.ICheckUserExistenceUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object SplashModule {


    @Provides
    @Singleton
    fun provideCheckUserExistenceUseCase(
        repository: SessionManagerRepositoryInterface
    ): ICheckUserExistenceUseCase {
        return CheckUserExistenceUseCase(repository)
    }
}
