package com.habiba.ui.welcomeScreen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.AbsoluteRoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.habiba.core.ui.theme.Beige
import com.habiba.core.ui.theme.Green
import com.habiba.core.ui.theme.ZarahTypography
import com.habiba.ui.R

@Composable
fun AppFunctionalityDescription(
     title: String
){
    val shape =
        AbsoluteRoundedCornerShape(
            topLeft = dimensionResource(R.dimen.description_corner_round),
            bottomLeft = dimensionResource(R.dimen.description_corner_round)
        )
    Text(
        text = title,
        modifier = Modifier
            .width(dimensionResource(R.dimen.description_width))
            .shadow(dimensionResource(R.dimen.shadow_elavation), shape, clip = true)
            .background(color = Green , shape)
            .padding(dimensionResource(R.dimen.description_internal_padding)),
        style = ZarahTypography.titleSmall,
        fontSize = dimensionResource(R.dimen.title_small_size).value.sp,
        fontFamily = FontFamily.SansSerif,
        color= Beige
    )


}

@Preview(showBackground = true)
@Composable
fun AppFunctionalityDescriptionPreview(){
    AppFunctionalityDescription(title = stringResource(R.string.app_description3))
}