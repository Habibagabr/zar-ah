package com.habiba.ui.cartScreenUi

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.unit.dp
import com.habiba.core.ui.components.LogoDesign
import com.habiba.core.ui.components.UserImage
import com.habiba.core.ui.theme.Green
import com.habiba.ui.R

// Top Row: Logo + User Image
@Composable
fun CartHeader(){
    Row(
        modifier = Modifier
            .padding(
                top = 20.dp ,
                start = 20.dp,
                end =20.dp

            )
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        LogoDesign(
            color = Green,
            logoModifier = Modifier,
        )
        UserImage()
    }



}
