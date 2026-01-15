package com.habiba.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import com.habiba.core.ui.theme.Beige
import com.habiba.core.ui.theme.Green
import com.habiba.core.ui.theme.LightGray
import com.habiba.core.ui.theme.ZarahTypography
import com.habiba.ui.R
import com.habiba.ui.Screens

@Composable
fun FinishingAuthentication(
    screenName: Screens,
    modifier: Modifier = Modifier,
    errorMsg: String? = null,
    onSignupClick: () -> Unit = {},
    onLoginClick: () -> Unit = {},
    onAlreadyHaveAccountClicked : () -> Unit = {},
    onDontHaveAccountClicked : () -> Unit = {},
    loading: Boolean = false
) {
    val (primaryId, prefixId, actionId) = when (screenName) {
        is Screens.SignupScreen -> Triple(
            R.string.auth_sign_up,
            R.string.auth_already_have_account_prefix,
            R.string.auth_action_sign_in
        )
        is Screens.LoginScreen -> Triple(
            R.string.auth_sign_in,
            R.string.auth_dont_have_account_prefix,
            R.string.auth_action_sign_up
        )
        is Screens.ForgotPasswordScreen -> Triple(
            R.string.auth_send_reset_link,
            R.string.auth_back_to_prefix,
            R.string.auth_action_sign_in
        )
    }

    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        AuthenticationBtn(
            text = stringResource(primaryId),
            onClick = if (screenName == Screens.SignupScreen) onSignupClick else onLoginClick
        )
        Spacer(Modifier.height(dimensionResource(R.dimen.auth_secondary_spacing)))
        if(errorMsg != null){
            Text(
                text = errorMsg,
                style = ZarahTypography.bodySmall,
                color = Color.Red
            )

        }
        if(loading){
            CircularProgressIndicator()
        }
        Spacer(Modifier.height(dimensionResource(R.dimen.auth_secondary_spacing)))
        AuthenticationText(
            prefix = stringResource(prefixId),
            action = stringResource(actionId),
            onActionClick = if (screenName == Screens.SignupScreen) onAlreadyHaveAccountClicked else onDontHaveAccountClicked
        )
    }
}



@Composable
fun AuthenticationBtn(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(dimensionResource(R.dimen.auth_button_corner))

    Button(
        onClick = onClick,
        modifier = modifier
            .width(dimensionResource(R.dimen.auth_button_width))
            .height(dimensionResource(R.dimen.auth_button_height)),
        shape = shape,
        colors = ButtonDefaults.buttonColors(
            containerColor = Beige,
            contentColor = Green
        ),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = dimensionResource(R.dimen.auth_button_elevation_default),
            pressedElevation  = dimensionResource(R.dimen.auth_button_elevation_pressed)
        ),
        contentPadding = PaddingValues(
            horizontal = dimensionResource(R.dimen.auth_button_content_h_padding)
        )
    ) {
        Text(
            text = text,
            style = ZarahTypography.titleMedium,
            textAlign = TextAlign.Center
        )
    }
}


@Composable
fun AuthenticationText(
    prefix: String,
    action: String,
    onActionClick: () -> Unit,
) {
    Row(
        modifier = Modifier.clickable { onActionClick() },
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = prefix,
            style = ZarahTypography.bodySmall,
            color = LightGray,

        )
        Spacer(Modifier.width(dimensionResource(R.dimen.auth_text_gap)))
        Text(
            text = action,
            style = ZarahTypography.bodySmall,
            color = Green,
            modifier = Modifier.clickable { onActionClick() }
        )
    }
}
