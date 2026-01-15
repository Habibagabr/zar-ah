package com.habiba.ui.loginScreen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.habiba.core.ui.Home
import com.habiba.core.ui.SignUp
import com.habiba.core.ui.SplashScreen
import com.habiba.core.ui.WelcomeScreen
import com.habiba.core.ui.components.LogoDesign
import com.habiba.core.ui.theme.Beige
import com.habiba.core.ui.theme.Green
import com.habiba.core.ui.theme.ZarahTypography
import com.habiba.ui.R
import com.habiba.ui.Screens
import com.habiba.ui.components.AuthSideImage
import com.habiba.ui.components.FinishingAuthentication
import com.habiba.ui.components.InputFields
import com.habiba.ui.components.PasswordInputField

@Composable
fun LoginScreenUi(
    navController: NavController?=null,
    state: LoginState = LoginState(),
    onEvent: (LoginEvents) -> Unit = {}
) {
    Box(
        modifier = Modifier.fillMaxSize()
            .background(Green)
    ) {
        LogoDesign(
            color = Beige,
            logoModifier = Modifier.padding(
                start = dimensionResource(com.habiba.core.ui.R.dimen.logo_padding),
                top = dimensionResource(com.habiba.core.ui.R.dimen.logo_top_padding)
            )
        )
        Text(
            text = stringResource(R.string.login_header),
            color = Beige,
            style = ZarahTypography.bodyLarge,
            modifier = Modifier.padding(
                start = dimensionResource(com.habiba.core.ui.R.dimen.logo_padding),
                top = 170.dp
            )

        )
        AuthSideImage()

        // log in section
        Box(
            modifier = Modifier.align(Alignment.BottomCenter)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(dimensionResource(R.dimen.authen_section_height))
                    .clip(RoundedCornerShape(topEnd = dimensionResource(R.dimen.authen_section_clip)))
                    .background(Beige)
                    .padding(
                        top = dimensionResource(R.dimen.vertical_main_padding),
                        start = dimensionResource(R.dimen.horizontal_main_padding),
                        end = dimensionResource(R.dimen.horizontal_main_padding)
                    )
            ) {
                Column(
                    modifier = Modifier.padding(top = dimensionResource(R.dimen.authen_section_space))
                ) {


                    // EMAIL
                    InputFields(
                        label = stringResource(R.string.email),
                        placeholder = stringResource(R.string.email_placeholder),
                        value = state.userEmail,
                        onValueChange = { onEvent.invoke(LoginEvents.EmailChanged(it)) },
                        errorText = state.emailError
                    )

                    Spacer(Modifier.height(dimensionResource(R.dimen.vertical_main_padding)))

                    Column(
                        verticalArrangement = Arrangement.spacedBy(2.dp)
                    ){
                        // PASSWORD
                        PasswordInputField(
                            label = stringResource(R.string.password),
                            placeholder = stringResource(R.string.password_placeholder),
                            value = state.userPassword,
                            onValueChange = {onEvent.invoke(LoginEvents.PasswordChanged(it)) },
                            errorText = state.passwordError
                        )
                        Box(
                            modifier = Modifier.fillMaxWidth()
                                .clickable {

                                }
                        )
                        {
                            Text(
                                text = stringResource(R.string.forgot_password),
                                color = Green,
                                fontSize = 16.sp,
                                modifier = Modifier.align(Alignment.CenterEnd)
                            )
                        }


                    }

                    Box(Modifier.padding(top = 20.dp).fillMaxWidth(), contentAlignment = Alignment.Center) {
                        FinishingAuthentication(
                            screenName = Screens.LoginScreen,
                            onLoginClick = { onEvent.invoke(LoginEvents.LoginPressed) },
                            onDontHaveAccountClicked = {
                                navController?.navigate(SignUp){
                                    popUpTo(WelcomeScreen)
                                }
                            }
                        )
                    }
                    if (state.loginSuccess){
                        navController?.navigate(Home){
                            popUpTo(SplashScreen)
                        }
                    }
                    else{
                        Text(
                            text = stringResource(R.string.login_error),
                            color = Green,
                            fontSize = 16.sp,
                        )
                    }

                }

            }
        }
    }
}
