package com.habiba.ui.cameraViewModel

import android.util.Log
import com.habiba.domain.IcameraUseCase.IGetCameraUseCase
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CameraViewModel @Inject constructor(
    private val getCameraPlantsUseCase: IGetCameraUseCase) : ViewModel() {

    private val _state = MutableStateFlow(CameraState())
    val state: StateFlow<CameraState> = _state

    init{
        Log.d("cameraViewModel","view model initializaation")
        onEvent(CameraEvent.LoadPlantImages)
    }

    fun onEvent(event: CameraEvent) {
        when (event) {
            CameraEvent.OpenCamera -> {
                // no use
            }
            CameraEvent.RequestCameraPermission -> {
                // no use
                _state.update { it.copy(isCameraPermissionGranted = true) }
            }
            is CameraEvent.OnImageCaptured -> {
                _state.update {
                    it.copy(capturedImageUri = event.uri)
                }
            }
            is CameraEvent.LoadPlantImages -> {
                viewModelScope.launch {
                    getCameraPlantsUseCase().collect { list ->
                        Log.d("cameraViewModel","list size : ${list.size}")

                        _state.update {
                            it.copy(plantImages = list)
                        }
                    }
                }
            }
            CameraEvent.ConfirmSelection -> {
                // no use
            }
        }
    }
}
