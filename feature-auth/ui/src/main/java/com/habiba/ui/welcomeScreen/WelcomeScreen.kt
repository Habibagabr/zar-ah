package com.habiba.ui.welcomeScreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.AbsoluteRoundedCornerShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import androidx.navigation.NavController
import com.habiba.core.ui.SignUp
import com.habiba.core.ui.theme.Beige
import com.habiba.core.ui.theme.Green
import com.habiba.core.ui.theme.ZarahTypography
import com.habiba.ui.R

@Composable
fun WelcomeScreen(
    navController: NavController? = null
){
    Box(
        modifier = Modifier.fillMaxSize()
            .background(color = Green)
            .padding(top = dimensionResource(R.dimen.vertical_main_padding))
    )
    {

        Text(
            text = stringResource(id = R.string.welcoming),
            style = ZarahTypography.titleLarge,
            fontSize = dimensionResource(R.dimen.title_medium_size).value.sp,
            color = Beige,
            textAlign = TextAlign.Center,
            modifier = Modifier.align(Alignment.TopCenter)
                .padding(vertical = dimensionResource(R.dimen.vertical_welcoming_screen_padding))
                .width(dimensionResource(R.dimen.welcome_width))
        )
        val shape =
            AbsoluteRoundedCornerShape(topLeft = dimensionResource(R.dimen.welcome_topstart_round))

        Box(
            modifier = Modifier.align(Alignment.BottomEnd)
        ) {

            Column(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .fillMaxWidth()
                    .padding(start = dimensionResource(R.dimen.welcome_section_external_padding))
                    .height(dimensionResource(R.dimen.welcome_section_height))
                    .background(Beige, shape)
                    .clip(shape)
                    .padding(top = dimensionResource(R.dimen.welcome_section_internal_padding)),
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.small_column_padding))
            ) {
                AppFunctionalityDescription(stringResource(R.string.app_description1))
                AppFunctionalityDescription(stringResource(R.string.app_description2))
                AppFunctionalityDescription(stringResource(R.string.app_description3))
                AppFunctionalityDescription(stringResource(R.string.app_description4))


            }
            Image(
                painter = painterResource(id = R.drawable.welcoming_top_image),
                contentDescription = null,
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .offset(
                        x = dimensionResource(R.dimen.welcome_image_start_offset),
                        y = -dimensionResource(R.dimen.welcome_image_lift)
                    )
                    .zIndex(1f),
            )
            val btnShape = RoundedCornerShape(dimensionResource(R.dimen.button_corner))

            Button(
                onClick = {
                    navController?.navigate(SignUp)
                },
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .offset(
                        y = -dimensionResource(R.dimen.welcome_btn_lift)
                    )
                    .zIndex(1f),
                shape = btnShape,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Beige,
                    contentColor = Green
                ),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = dimensionResource(R.dimen.shadow_elavation)
                ),
                contentPadding = ButtonDefaults.ContentPadding
            ) {
                Text(
                    text = stringResource(R.string.get_started),
                    style = ZarahTypography.titleSmall,
                    fontSize = dimensionResource(R.dimen.title_small_size).value.sp,
                    fontFamily = FontFamily.SansSerif,
                )
            }
        }
    }


}

@Preview(showBackground = true)
@Composable
fun WelcomeScreenPreview(){
    WelcomeScreen()
}