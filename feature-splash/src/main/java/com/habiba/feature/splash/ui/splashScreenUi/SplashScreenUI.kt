package com.habiba.feature.splash.ui.splashScreenUi

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import com.habiba.core.ui.Home
import com.habiba.core.ui.R
import com.habiba.core.ui.WelcomeScreen
import com.habiba.core.ui.theme.Beige
import com.habiba.core.ui.theme.Green
import com.habiba.core.ui.theme.ZarahTypography
import com.habiba.feature.splash.ui.splashScreenViewModel.SplashScreenEvents
import com.habiba.feature.splash.ui.splashScreenViewModel.SplashScreenState
import kotlinx.coroutines.delay

@Composable
fun SplashScreenUi(
    navController: NavController? = null,
    state: SplashScreenState = SplashScreenState(),
    onEvent: (SplashScreenEvents) -> Unit = {}
    ) {

    LaunchedEffect(state.isLoading) {

        if(!state.isLoading){
            // make the splash screen appears and make this function
            if(state.loggedBefore){
                navController?.navigate(Home)
            }
            else{
                navController?.navigate(WelcomeScreen)
            }

        }
        else{
            delay(500)
            onEvent(SplashScreenEvents.Loading)
        }

    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(color = Green)
    ) {
        Image(
            painter = painterResource(id = com.habiba.feature.splash.R.drawable.splashscreen_top_image),
            contentDescription = null,
            modifier = Modifier.fillMaxWidth(),
            contentScale = ContentScale.FillWidth,
            alignment = Alignment.TopCenter
        )

        Column(
            modifier = Modifier.align(Alignment.Center),
            verticalArrangement = Arrangement.spacedBy(dimensionResource(id = R.dimen.small_column_padding))
        ) {
            Text(
                text = stringResource(id = R.string.app_name),
                modifier = Modifier.align(Alignment.CenterHorizontally),
                style = ZarahTypography.titleLarge,
                color = Beige,
            )
            Text(
                text = stringResource(id = R.string.app_slogen),
                modifier = Modifier.align(Alignment.CenterHorizontally),
                style = ZarahTypography.titleSmall,
                color = Beige,
            )

            if (state.isLoading) {
                Spacer(modifier = Modifier.height(dimensionResource(id = R.dimen.small_column_padding)))
                CircularProgressIndicator(
                    color = Beige,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SplashScreenPreview() {
    SplashScreenUi()
}
