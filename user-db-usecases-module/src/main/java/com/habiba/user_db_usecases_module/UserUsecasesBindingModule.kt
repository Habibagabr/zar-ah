package com.habiba.user_db_usecases_module

import com.habiba.data.dataSource.local.IUserDataServices
import com.habiba.data.repository.local.UserRepositoryImplementation
import com.habiba.domain.repository.IUserRepository
import com.habiba.domain.usecaseImplementation.*
import com.habiba.domain.usecaseInterface.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)

object UserUsecasesBindingModule {
        @Provides
        @Singleton
        fun provideCheckUserExistenceUseCase(
            repository: IUserRepository
        ): ICheckUserExistenceLogIn = CheckUserExistenceLogIn(repository)

        @Provides
        @Singleton
        fun provideGetUserByEmailUseCase(
            repository: IUserRepository
        ): IGetUserByEmail = GetUserByEmail(repository)

        @Provides
        @Singleton
        fun provideUpdateUserImage(
            repository: IUserRepository
        ): IUpdateUserImage = UpdateUserImage(repository)

        @Provides
        @Singleton
        fun provideUpdateUserName(
            repository: IUserRepository
        ): IUpdateUserName = UpdateUserName(repository)

        @Provides
        @Singleton
        fun provideUpdateUserPassword(
            repository: IUserRepository
        ): IUpdateUserPassword = UpdateUserPassword(repository)

        @Provides
        @Singleton
        fun provideCheckIfUserExistsUseCase(
            repository: IUserRepository
        ): ICheckIfUserExist = CheckIfUserExists(repository)


        @Provides
        @Singleton
        fun provideGetUserUseCase(
            repository: IUserRepository
        ): IGetUser = GetUser(repository)

        @Provides
        @Singleton
        fun provideAddNewCartItemUseCase(
            repository: IUserRepository
        ): IAddNewCartItem = AddNewCartItem(repository)

        @Provides
        @Singleton
        fun provideGetCartItemsUseCase(
            repository: IUserRepository
        ): IGetCartItems = GetAllCartItems(repository)

        @Provides
        @Singleton
        fun provideDeleteCartItemUseCase(
            repository: IUserRepository
        ): IDeleteCartItem = DeleteCartItem(repository)

        @Provides
        @Singleton
        fun provideIncrementQuantityUseCase(
            repository: IUserRepository
        ): IIncrementQuantity = IncrementQuantity(repository)

        @Provides
        @Singleton
        fun provideDecrementQuantityUseCase(
            repository: IUserRepository
        ): IDecrementQuantity = DecrementQuantity(repository)

        @Provides
        @Singleton
        fun provideAddNewCaringItemUseCase(
            repository: IUserRepository
        ): IAddNewCaringItem = AddNewCaringItem(repository)

        @Provides
        @Singleton
        fun provideGetCaringItemsUseCase(
            repository: IUserRepository
        ): IGetCaringItems = GetAllCaringItems(repository)

        @Provides
        @Singleton
        fun provideMarkPlantAsWateredUseCase(
            repository: IUserRepository
        ): IMarkPlantAsWatered = MarkPlantAsWatered(repository)

        @Provides
        @Singleton
        fun provideUserRepository(
                dao: IUserDataServices
        ): IUserRepository = UserRepositoryImplementation(
                dao
        )

        @Provides
        @Singleton
        fun provideAddNewUser(
            repository: IUserRepository
        ): IAddNewUser = AddNewUser(repository)

        @Provides
        @Singleton
        fun provideDeleteCartItems(
            repository: IUserRepository
        ): IDeleteCartItems = DeleteCartItems(repository)





}

