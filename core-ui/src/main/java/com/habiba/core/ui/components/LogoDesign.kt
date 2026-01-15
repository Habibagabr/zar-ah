package com.habiba.core.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.habiba.core.ui.R
import com.habiba.core.ui.theme.Green
import com.habiba.core.ui.theme.Yellow
import com.habiba.core.ui.theme.ZarahTypography

@Composable
fun LogoDesign(
    color: Color,
    logoModifier: Modifier
){
    Box(
        modifier = logoModifier.padding(top=30.dp),
        contentAlignment = Alignment.Center

    ){
        Box() {


            Text(
                text = stringResource(R.string.app_name),
                color = color,
                style = ZarahTypography.titleLarge,
                fontSize = dimensionResource(R.dimen.title_medium_size).value.sp,

                )
            Image(
                painter = painterResource(R.drawable.logo_shape),
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .padding(start = dimensionResource(R.dimen.logo_image_start_padding))
                    .align(Alignment.TopEnd)
                    .size(dimensionResource(R.dimen.logo_image_size))
                    .rotate(-dimensionResource(R.dimen.logo_image_rotation).value)
            )
        }



    }

}

@Preview
@Composable
fun LogoDesignPreview(){
    LogoDesign(
        color = Green,
        logoModifier = Modifier
    )

}