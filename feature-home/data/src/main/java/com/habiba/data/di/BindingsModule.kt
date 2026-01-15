package com.habiba.data.di

import com.habiba.data.dataSource.local.dao.IPlantCacheService
import com.habiba.data.dataSource.local.dao.PlantCacheService
import com.habiba.data.dataSource.local.db.HomeDb
import com.habiba.data.dataSource.remote.service.IPlantRemoteService
import com.habiba.data.dataSource.remote.service.PlantRemoteService
import com.habiba.data.dataSource.remote.service.PlantRemoteServiceImpl
import com.habiba.data.repository.localRepo.PlantsLocalRepositoryImpl
import com.habiba.data.repository.remoteRepo.IPlantsRemoteRepository
import com.habiba.data.repository.remoteRepo.PlantsRemoteRepository
import com.habiba.domain.repository.IPlantsLocalRepository
import com.habiba.feature.home.data.dataSource.local.dao.PlantDaoService
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object BindingsModule {

    @Provides
    @Singleton
    fun provideRemoteService(
        api: PlantRemoteService
    ): IPlantRemoteService {
        return PlantRemoteServiceImpl(api)
    }

    @Provides
    @Singleton
    fun provideRemoteRepository(
        service: IPlantRemoteService
    ): IPlantsRemoteRepository {
        return PlantsRemoteRepository(service)
    }

    @Provides
    @Singleton
    fun provideCacheService(
        dao: PlantDaoService
    ): IPlantCacheService {
        return PlantCacheService(dao)
    }



    @Provides
    @Singleton
    fun provideLocalRepository(
        service: IPlantsRemoteRepository,
        db: HomeDb,
        cache: IPlantCacheService
    ): IPlantsLocalRepository {
        return PlantsLocalRepositoryImpl(
            service = service,
            db = db,
            cache = cache
        )
    }

}
