package com.habiba.domain_di

import com.habiba.domain.IcameraUseCase.GetCameraPlantsUseCase
import com.habiba.domain.IcameraUseCase.IGetCameraUseCase
import com.habiba.domain.useCases.iHomeUseCases.IGetAllPlantsUseCase

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object CameraUseCasesModule {
    @Provides
    @Singleton
    fun provideCameraUseCase(
        getAllPlantsUseCase: IGetAllPlantsUseCase
    ): IGetCameraUseCase {
        return GetCameraPlantsUseCase(getAllPlantsUseCase)
    }
}
