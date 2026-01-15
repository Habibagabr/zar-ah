package com.habiba.ui.cameraScreenUi

import android.Manifest
import android.graphics.Bitmap
import android.graphics.ImageDecoder
import android.net.Uri
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGesturesAfterLongPress
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.habiba.core.ui.components.ApplicationHeader
import com.habiba.core.ui.theme.Beige
import com.habiba.core.ui.theme.Green
import com.habiba.ui.cameraViewModel.CameraState
import kotlin.math.roundToInt

data class Sticker(
    val id: String,
    val url: String,
    var offsetX: Float = 0f,
    var offsetY: Float = 0f
)

@RequiresApi(Build.VERSION_CODES.P)
@Composable
fun CameraScreen(
    state: CameraState,
    navController: NavController,
) {
    val context = LocalContext.current
    var imageUri by remember { mutableStateOf<Uri?>(null) }
    var bitmap by remember { mutableStateOf<Bitmap?>(null) }

    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture(),
        onResult = { success ->
            if (success) {
                imageUri?.let { uri ->
                    val source = ImageDecoder.createSource(context.contentResolver, uri)
                    bitmap = ImageDecoder.decodeBitmap(source)
                }
            }
        }
    )

    val permissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
        onResult = { isGranted ->
            if (isGranted) {
                imageUri = createImageUri(context)
                imageUri?.let { cameraLauncher.launch(it) }
            }
        }
    )


    val stickers = remember { mutableStateListOf<Sticker>() }
    var isOverRecycleBin by remember { mutableStateOf(false) }

    var backgroundColor by remember { mutableStateOf(Beige) }

    Column(
        modifier = Modifier.fillMaxSize()
            .background(backgroundColor),
    ) {
        ApplicationHeader(
            haveBackButton = true,
            onBack = navController::popBackStack,
            logoColor = Green,
            navController = navController,
            userImage = state?.userImage
        )

        if(bitmap!=null) {
            Box(
                modifier = Modifier
                    .size(60.dp)
                    .background(Color.Transparent),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Recycle Bin",
                    tint = if (isOverRecycleBin) Color.Red else Green,
                    modifier = Modifier.size(40.dp)

                )
            }
        }



        if(bitmap!=null) {backgroundColor= Color.Black} else {backgroundColor= Beige}
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .background(Color.Transparent)
        ) {
            bitmap?.let {
                Image(
                    bitmap = it.asImageBitmap(),
                    contentDescription = "Captured Image",
                    modifier = Modifier.fillMaxSize()
                )
            } ?: Column(
                modifier = Modifier
                    .align(Alignment.Center)
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "🌱 Now You Can Try Your Plant Before Buying",
                    style = MaterialTheme.typography.titleMedium.copy(
                        color = Green,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    ),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(50.dp))

                Button(
                    onClick = {
                        permissionLauncher.launch(Manifest.permission.CAMERA)
                    },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF57855E),
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(50),
                    modifier = Modifier
                        .height(50.dp)
                        .width(200.dp)
                        .shadow(8.dp, RoundedCornerShape(50))
                ) {

                    Text(
                        text = "Open Camera",
                        style = MaterialTheme.typography.labelLarge.copy(
                            fontSize = 18.sp,
                            fontWeight = FontWeight.SemiBold
                        )
                    )
                }
            }

            stickers.forEachIndexed { idx, sticker ->
                AsyncImage(
                    model = sticker.url,
                    contentDescription = "Sticker",
                    modifier = Modifier
                        .offset {
                            IntOffset(sticker.offsetX.roundToInt(), sticker.offsetY.roundToInt())
                        }
                        .size(200.dp)
                        .pointerInput(Unit) {
                            detectDragGesturesAfterLongPress(
                                onDrag = { change, dragAmount ->
                                    stickers[idx] = stickers[idx].copy(
                                        offsetX = stickers[idx].offsetX + dragAmount.x,
                                        offsetY = stickers[idx].offsetY + dragAmount.y
                                    )
                                    change.consume()
                                },
                                onDragEnd = {
                                    if (isOverRecycleBin) {
                                        stickers.removeAt(idx)
                                    }
                                    isOverRecycleBin = false
                                },
                                onDragCancel = {
                                    if (isOverRecycleBin) {
                                        stickers.removeAt(idx)
                                    }
                                    isOverRecycleBin = false
                                }
                            )
                        }
                )
            }


            LaunchedEffect(stickers.size) {
                snapshotFlow { stickers.lastOrNull() }
                    .collect { sticker ->
                        if (sticker != null) {
                            isOverRecycleBin =
                                sticker.offsetY < 150f && sticker.offsetX < 150f
                        }
                    }
            }
        }

        if(bitmap!=null){
            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .padding(bottom = 30.dp)
                    .background(Color.Transparent),
            ) {
                itemsIndexed(state.plantImages, key = { index, url -> index }) { index, url ->
                    Box(
                        modifier = Modifier
                            .height(120.dp)
                            .padding(start=10.dp , bottom = 10.dp)
                            .background(Color(0XFFFFFFEF), RoundedCornerShape(20.dp))
                            .pointerInput(Unit) {
                                detectDragGesturesAfterLongPress(
                                    onDragStart = {
                                        val newSticker = Sticker(
                                            id = index.toString() + "_" + System.currentTimeMillis(),
                                            url = url,
                                            offsetX = 200f,
                                            offsetY = 200f
                                        )
                                        stickers.add(newSticker)
                                    },
                                    onDrag = { change, dragAmount ->
                                        val lastIndex = stickers.lastIndex
                                        if (lastIndex >= 0) {
                                            stickers[lastIndex] = stickers[lastIndex].copy(
                                                offsetX = stickers[lastIndex].offsetX + dragAmount.x,
                                                offsetY = stickers[lastIndex].offsetY + dragAmount.y
                                            )
                                        }
                                        change.consume()
                                    },
                                    onDragEnd = {
                                        val lastIndex = stickers.lastIndex
                                        if (isOverRecycleBin && lastIndex >= 0) {
                                            stickers.removeAt(lastIndex)
                                        }
                                        isOverRecycleBin = false
                                    },
                                    onDragCancel = {
                                        val lastIndex = stickers.lastIndex
                                        if (isOverRecycleBin && lastIndex >= 0) {
                                            stickers.removeAt(lastIndex)
                                        }
                                        isOverRecycleBin = false
                                    }
                                )
                            }
                    ) {
                        AsyncImage(
                            model = url,
                            contentDescription = "Side Image",
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                }
            }

        }

    }
}
