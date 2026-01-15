package com.habiba.user_db_module

import android.app.Application
import androidx.room.Room
import com.habiba.data.dataSource.local.IUserDataServices
import com.habiba.data.dataSource.local.UserDataBase
import com.habiba.data.dataSource.local.UserDataServices
import com.habiba.data.dataSource.local.UserDatabaseDao
import com.habiba.data.repository.local.UserRepositoryImplementation
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UserDataBaseBindingModule {
    @Provides
    @Singleton
    fun provideUserDatabase(app: Application): UserDataBase {
        return Room.databaseBuilder(
            app,
            UserDataBase::class.java,
            "user_db"
        )
            .fallbackToDestructiveMigration(false)
            .build()
    }
    @Provides
    @Singleton
    fun provideUserDao(
        db: UserDataBase
    ): UserDatabaseDao {
        return db.userDao()

    }

    @Provides
    @Singleton
    fun bindUserDataService(
        dao: UserDatabaseDao
    ): IUserDataServices {
        return UserDataServices(dao)
    }








}