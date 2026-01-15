package com.habiba.core.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.navigation.NavController
import com.habiba.core.ui.R
import com.habiba.core.ui.theme.Green

@Composable
fun ApplicationHeader(
    haveBackButton: Boolean = false,
    onBack: () -> Unit = {},
    logoColor: Color = Green,
    navController: NavController?,
    userImage: String? = null
){
    Row(
        modifier = Modifier
            .padding(
                top = dimensionResource(R.dimen.small_column_padding),
                start = dimensionResource(R.dimen.horizontal_main_padding),
                end = dimensionResource(R.dimen.horizontal_main_padding)
            )
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (haveBackButton) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ){
                BackButtonCircleSurface(onBack = onBack)
                LogoDesign(
                    color = logoColor,
                    logoModifier = Modifier,
                )
            }
        }
        else
            LogoDesign(
                color = logoColor,
                logoModifier = Modifier,
            )
        UserImage(
            navController=navController,
            userImage =userImage
        )
    }
}