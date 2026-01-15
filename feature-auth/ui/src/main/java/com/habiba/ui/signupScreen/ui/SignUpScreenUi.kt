package com.habiba.ui.signupScreen.ui

import androidx.compose.foundation.background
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.habiba.core.ui.Home
import com.habiba.core.ui.LogIn
import com.habiba.core.ui.SignUp
import com.habiba.core.ui.SplashScreen
import com.habiba.core.ui.components.LogoDesign
import com.habiba.core.ui.components.SuccessDialog
import com.habiba.core.ui.theme.Beige
import com.habiba.core.ui.theme.Green
import com.habiba.core.ui.theme.ZarahTypography
import com.habiba.ui.R
import com.habiba.ui.Screens
import com.habiba.ui.components.AuthSideImage
import com.habiba.ui.components.FinishingAuthentication
import com.habiba.ui.components.InputFields
import com.habiba.ui.components.PasswordInputField
import com.habiba.ui.signupScreen.signupViewModel.SignupEvents
import com.habiba.ui.signupScreen.signupViewModel.SignupState
import kotlinx.coroutines.delay

@Composable
fun SignUpScreenUi(
    navController: NavController?=null,
    state: SignupState = SignupState(),
    onEvent: (SignupEvents) -> Unit = {}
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
            text = stringResource(R.string.signup_header),
            color = Beige,
            style = ZarahTypography.bodyLarge,
            modifier = Modifier.padding(
                start = dimensionResource(com.habiba.core.ui.R.dimen.logo_padding),
                top = 170.dp
            )

        )
        AuthSideImage()

        // sign up section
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

                    // NAME
                    InputFields (
                        label = stringResource(R.string.user_name),
                        placeholder = stringResource(R.string.user_name_placeholder),
                        value = state.userName,
                        onValueChange = { onEvent(SignupEvents.NameChanged(it))},
                        errorText = state.userNameError
                    )

                    Spacer(Modifier.height(dimensionResource(R.dimen.vertical_main_padding)))

                    // EMAIL
                    InputFields (
                        label = stringResource(R.string.email),
                        placeholder = stringResource(R.string.email_placeholder),
                        value = state.email,
                        onValueChange = { onEvent(SignupEvents.EmailChanged(it)) },
                        errorText = state.emailError
                    )

                    Spacer(Modifier.height(dimensionResource(R.dimen.vertical_main_padding)))

                    // PASSWORD
                    PasswordInputField (
                        label = stringResource(R.string.password),
                        placeholder = stringResource(R.string.password_placeholder),
                        value = state.password,
                        onValueChange = { onEvent(SignupEvents.PasswordChanged(it)) },
                        errorText = state.passwordError
                    )

                    Spacer(Modifier.height(dimensionResource(R.dimen.vertical_main_padding)))

                    // CONFIRM PASSWORD
                    PasswordInputField (
                        label = stringResource(R.string.confirm_password),
                        placeholder = stringResource(R.string.confirm_password_placeholder),
                        value = state.confirmPassword,
                        onValueChange = { onEvent(SignupEvents.ConfirmChanged(it)) },
                        errorText = state.confirmPasswordError
                    )
                    Box(Modifier.padding(top = 20.dp).fillMaxWidth(), contentAlignment = Alignment.Center) {
                        FinishingAuthentication (
                            screenName = Screens.SignupScreen,
                            onSignupClick = {
                                onEvent(SignupEvents.SignupPressed(state.userName, state.email, state.password, state.confirmPassword)) },
                            onAlreadyHaveAccountClicked = {
                                navController?.navigate(LogIn){
                                    popUpTo(SignUp)
                                }
                            },
                            errorMsg = state.signupError
                        )
                    }

                }

                if (state.signupSuccess) {
                    SuccessDialog {}
                    LaunchedEffect(Unit) {
                        delay(500)
                        navController?.navigate(Home) {
                            popUpTo(SplashScreen) {
                                inclusive = false
                            }
                        }

                    }


                }

            }
        }
    }
}
