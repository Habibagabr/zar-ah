package com.habiba.ui.detailsScreenUi

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.unit.dp
import com.habiba.core.ui.components.LogoDesign
import com.habiba.core.ui.components.UserImage
import com.habiba.core.ui.theme.Beige
import com.habiba.core.ui.theme.Green
import com.habiba.ui.R

@Composable

fun TopBar(
    onNavigationClick: () -> Unit
) {
    // Top Row: Logo + User Image
        Row(
            modifier = Modifier
                .padding(
                    top = 35.dp,
                    start = dimensionResource(R.dimen.horizontal_main_padding),
                    end = dimensionResource(R.dimen.horizontal_main_padding)

                )
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            LogoDesign(
                color = Beige,
                logoModifier = Modifier.align(Alignment.CenterVertically)
            )

            UserImage(backgroundColor = Beige)
        }
    }


