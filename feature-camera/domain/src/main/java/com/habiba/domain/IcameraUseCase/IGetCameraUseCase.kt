package com.habiba.domain.IcameraUseCase

import kotlinx.coroutines.flow.Flow

interface IGetCameraUseCase {
     operator fun invoke(): Flow<List<String>>
}