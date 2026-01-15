package com.habiba.ui.HomeScreensUi

import android.content.Intent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.habiba.core.ui.theme.Beige
import com.habiba.core.ui.theme.Yellow
import com.habiba.ui.R
import com.habiba.ui.homeScreenViewModel.HomeEvents
import com.habiba.ui.homeScreenViewModel.HomeState
import androidx.core.net.toUri
import com.habiba.core.ui.theme.Green
import com.habiba.core.ui.theme.ZarahTypography

@Composable
fun RandomPlantItem(
    state: HomeState,
    onEvent: (HomeEvents) -> Unit,
    modifier: Modifier
) {
    val context = LocalContext.current
    state.randomItem?.let { item ->
        Box(
            modifier = modifier
        ) {
            // Background image
            AsyncImage(
                model = item.plant.randomImage,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .matchParentSize()
                    .clip(RoundedCornerShape(dimensionResource(R.dimen.corner_radius)))
            )

            // Dark overlay
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(Color.Black.copy(alpha = 0.5f))
            )

            // Content
            Column(
                modifier = Modifier
                    .padding(dimensionResource(R.dimen.small_column_padding))
                    .fillMaxWidth(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                // Top text
                Text(
                    text = stringResource(R.string.random_text), // "Nature's Daily Whisper"
                    color = Beige,
                    style = ZarahTypography.headlineMedium,

                )

                // Center text
                Column(
                    modifier = Modifier.fillMaxWidth()
                        .padding( dimensionResource(R.dimen.top_padding)),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = item.plant.name,
                        color = Yellow,
                        style = ZarahTypography.titleMedium,
                        fontSize = 22.sp
                    )
                    Text(
                        text = item.plant.randomFact,
                        color = Beige,
                        style = typography.bodyMedium,
                        textAlign = TextAlign.Center
                    )
                }

                // Bottom button
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    Button(
                        onClick = {
                            val intent = Intent(Intent.ACTION_VIEW).apply {
                                data = item.plant.randomWikiLink.toUri()
                            }
                            context.startActivity(intent)
                        },
                        shape = RoundedCornerShape(dimensionResource(R.dimen.corner_radius)),
                        colors = androidx.compose.material3.ButtonDefaults.buttonColors(
                            containerColor = Green,
                            contentColor = Beige
                        )
                    ) {
                        Text(text = stringResource(R.string.know_more))
                    }
                }
            }
        }
    }
}
