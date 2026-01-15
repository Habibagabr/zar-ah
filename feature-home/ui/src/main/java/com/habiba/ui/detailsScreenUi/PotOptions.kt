package com.habiba.ui.detailsScreenUi

import android.graphics.Color.parseColor
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.habiba.domain.model.PotOption
import androidx.core.graphics.toColorInt
@Composable
fun PotOptions(
    onColorClick: (String) -> Unit,
    pot: List<PotOption>,
    modifier: Modifier = Modifier
) {
    LazyRow(
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        modifier = modifier
    ) {
        items(pot){ potOption ->
            ColorCircle(potOption = potOption, onColorClick = {
                onColorClick(potOption.image)
            })
        }
    }
}

@Composable
fun ColorCircle(potOption: PotOption, onColorClick: () -> Unit) {
    Box(
        modifier = Modifier
            .size(35.dp)
            .clip(CircleShape)
            .shadow(8.dp, CircleShape)
            .background(Color(potOption.color.toColorInt()))
            .clickable { onColorClick() }
    )
}
