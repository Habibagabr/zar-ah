package com.habiba.domain_di

import com.habiba.domain.repository.IPlantsLocalRepository
import com.habiba.domain.useCases.detailsUseCaseImplementation.GetPlantById
import com.habiba.domain.useCases.homeUseCasesImplementation.GetAllPlantsUseCase
import com.habiba.domain.useCases.homeUseCasesImplementation.GetPlantByNameUseCase
import com.habiba.domain.useCases.homeUseCasesImplementation.GetPlantsByCategoryUseCase
import com.habiba.domain.useCases.homeUseCasesImplementation.GetPlantsByNearestShopUseCase
import com.habiba.domain.useCases.homeUseCasesImplementation.GetRandomPlantUseCase
import com.habiba.domain.useCases.homeUseCasesImplementation.RefreshAllPlantsUseCase
import com.habiba.domain.useCases.iDetailsUseCase.IGetPlantById
import com.habiba.domain.useCases.iHomeUseCases.IGetAllPlantsUseCase
import com.habiba.domain.useCases.iHomeUseCases.IGetPlantByNameUseCase
import com.habiba.domain.useCases.iHomeUseCases.IGetPlantsByCategoryUseCase
import com.habiba.domain.useCases.iHomeUseCases.IGetPlantsByNearestShop
import com.habiba.domain.useCases.iHomeUseCases.IGetRandomPlantUseCase
import com.habiba.domain.useCases.iHomeUseCases.IRefreshItemsUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object HomeUseCasesModule {

    @Provides
    @Singleton
    fun providesRandomPlantUC(): IGetRandomPlantUseCase =
        GetRandomPlantUseCase()

    @Provides
    @Singleton
    fun provideAllPlantsUC(repo: IPlantsLocalRepository): IGetAllPlantsUseCase =
        GetAllPlantsUseCase(repo)

    @Provides
    @Singleton
    fun provideRefreshPlantsUseCase(repo: IPlantsLocalRepository): IRefreshItemsUseCase =
        RefreshAllPlantsUseCase(repo)

    @Provides
    @Singleton
    fun provideSearchUseCase(): IGetPlantByNameUseCase = GetPlantByNameUseCase()

    @Provides
    @Singleton
    fun provideFilterByCategoryUseCase(): IGetPlantsByCategoryUseCase = GetPlantsByCategoryUseCase()

    @Provides
    @Singleton
    fun provideNearestUC(): IGetPlantsByNearestShop = GetPlantsByNearestShopUseCase()

    @Provides
    @Singleton
    fun providePlantById(
        repository: IPlantsLocalRepository
    ): IGetPlantById = GetPlantById(
        repository

    )



}
