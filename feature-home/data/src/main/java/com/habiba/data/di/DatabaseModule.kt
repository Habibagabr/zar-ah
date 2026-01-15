package com.habiba.data.di

import android.content.Context
import androidx.room.Room
import com.habiba.data.dataSource.local.db.HomeDb
import com.habiba.feature.home.data.dataSource.local.dao.PlantDaoService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideHomeDb(@ApplicationContext context: Context): HomeDb =
        Room.databaseBuilder(context, HomeDb::class.java, "home-db")
            .fallbackToDestructiveMigration(true)
            .build()

    @Provides
    fun providePlantDao(db: HomeDb): PlantDaoService = db.plantDaoService()
}
