package com.habiba.ui.cameraScreenUi

import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.*

data class ImageData(
    val id: String,
    val url: String
)

fun <T> MutableList<T>.move(from: Int, to: Int) {
    if (from == to) return
    val item = removeAt(from)
    add(to, item)
}

class DragDropListState(
    val lazyListState: LazyListState,
    private val onMove: (Int, Int) -> Unit
) {
    var currentIndexOfDraggedItem by mutableStateOf<Int?>(null)
    var draggedDistance by mutableStateOf(0f)

    fun onDragStart(index: Int) {
        currentIndexOfDraggedItem = index
        draggedDistance = 0f
    }

    fun onDrag(dragAmountY: Float) {
        draggedDistance += dragAmountY
    }

    fun onDragEnd() {
        currentIndexOfDraggedItem = null
        draggedDistance = 0f
    }
}

@Composable
fun rememberDragDropListState(
    onMove: (Int, Int) -> Unit
): DragDropListState {
    val lazyListState = rememberLazyListState()
    return remember { DragDropListState(lazyListState, onMove) }
}
