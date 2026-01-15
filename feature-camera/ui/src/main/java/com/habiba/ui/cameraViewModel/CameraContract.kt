package com.habiba.ui.cameraViewModel

import android.net.Uri

data class CameraState(
    val capturedImageUri: Uri? = null,
    val plantImages: List<String> = emptyList(),
    val isCameraPermissionGranted: Boolean = false,
    val userImage: String? = null
)

sealed class CameraEvent {
    object OpenCamera : CameraEvent()
    object RequestCameraPermission : CameraEvent()
    data class OnImageCaptured(val uri: Uri) : CameraEvent()
    object LoadPlantImages : CameraEvent()
    object ConfirmSelection : CameraEvent()

}
