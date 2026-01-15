package com.habiba.ui.userProfile

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.habiba.core.ui.Home
import com.habiba.core.ui.R
import com.habiba.core.ui.SignUp
import com.habiba.core.ui.components.ApplicationHeader
import com.habiba.core.ui.components.ConfirmationDialog
import com.habiba.core.ui.components.SuccessDialog
import com.habiba.core.ui.theme.Beige
import com.habiba.core.ui.theme.Green
import com.habiba.core.ui.theme.LightGray
import com.habiba.core.ui.theme.ZarahTypography
import com.habiba.ui.components.PasswordInputField

@Composable
fun UserProfileScreenUi(
    navController: NavController? = null,
    state: UserProfileState ? = null,
    onEvent: (UserProfileEvent) -> Unit

) {
    var userNamePressed by remember { mutableStateOf(false) }
    var confirmUserNameChange by remember { mutableStateOf(false) }
    var newUserName by remember { mutableStateOf("") }

    var passwordNamePressed by remember { mutableStateOf(false) }
    var confirmPasswordChange by remember { mutableStateOf(false) }
    var newUserPassword by remember { mutableStateOf("") }
    var isPasswordVisible by remember { mutableStateOf(false) }

    var logoutPressed by remember { mutableStateOf(false) }


    Column(
        modifier = Modifier.fillMaxSize()
            .background(Beige)
            .padding(top = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(25.dp)
    ) {
        ApplicationHeader(
            logoColor = Green,
            haveBackButton = true,
            onBack = {
                navController?.navigate(Home)
            },
            navController = navController
        )

        //profile header
        Text(
            text = "Your Profile",
            color = Green,
            style = ZarahTypography.titleMedium,
            fontSize = 26.sp
        )

        //profile image
        Box(
            modifier = Modifier
                .padding(top = 10.dp)
                .width(150.dp).height(150.dp)

        ) {
            AsyncImage(
                model = state?.userData?.userImage ?: R.drawable.user1,
                contentDescription = "user profile",
                contentScale = ContentScale.Crop,
                alignment = Alignment.Center,
                modifier = Modifier
                    .clip(CircleShape)
                    .background(Green)
            )

            Icon(
                painter = painterResource(id = R.drawable.edit),
                contentDescription = "edit profile",
                tint = Beige,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .size(30.dp)
                    .offset(x = -(5).dp, y = -(5).dp)
                    .background(Green, RoundedCornerShape(10.dp))
                    .padding(5.dp)
            )

        }
        Text(
            text = state?.userData?.userName ?: "user",
            color = Green,
            style = ZarahTypography.titleMedium,
            fontSize = 22.sp
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically

        ) {
            Image(
                painter = painterResource(id = R.drawable.userclicked),
                contentDescription = null,
                modifier = Modifier
                    .padding(end = 10.dp)
                    .size(25.dp)
            )

            OutlinedTextField(
                value = state?.userName ?: "came null from view model ",
                onValueChange = { newValue ->
                    newUserName = newValue
                    onEvent.invoke(UserProfileEvent.UserNameChange(newValue))
                },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Green,
                    unfocusedBorderColor = LightGray,
                    cursorColor = Green,
                    focusedContainerColor = Beige,
                    unfocusedContainerColor = Beige,
                    unfocusedTextColor = LightGray,
                    focusedTextColor = Green,
                ),
                readOnly = !userNamePressed,
            )

            Icon(
                painter = if (userNamePressed)
                    painterResource(id = R.drawable.check)
                else
                    painterResource(id = R.drawable.edit),
                contentDescription = null,
                tint = Green,
                modifier = Modifier
                    .clickable {
                        if (userNamePressed) {
                            confirmUserNameChange = true
                        }
                        userNamePressed = !userNamePressed
                        if (!userNamePressed) {
                            newUserName = state?.userName ?: ""
                        }
                    }
                    .padding(10.dp)
                    .size(25.dp)
            )


        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(id = R.drawable.password),
                contentDescription = null,
                modifier = Modifier
                    .padding(end = 10.dp)
                    .size(25.dp),
                tint = Green
            )
            OutlinedTextField(
                value = state?.userData?.password ?: "came null from view model ",
                onValueChange = { newValue ->
                    newUserPassword = newValue
                    onEvent.invoke(UserProfileEvent.PasswordChange(newValue))
                },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Green,
                    unfocusedBorderColor = LightGray,
                    cursorColor = Green,
                    focusedContainerColor = Beige,
                    unfocusedContainerColor = Beige,
                    unfocusedTextColor = LightGray,
                    focusedTextColor = Green,
                ),
                trailingIcon = {

                    Icon(
                        painter =  if (isPasswordVisible==false) painterResource(id = com.habiba.ui.R.drawable.unvisiblepassword) else painterResource(id = com.habiba.ui.R.drawable.visiblepassword),
                        modifier = Modifier.padding(end = 10.dp)
                            .clickable { isPasswordVisible = !isPasswordVisible },
                        contentDescription = null,
                        tint = LightGray,
                    )
                },
                visualTransformation = if(isPasswordVisible==false) PasswordVisualTransformation() else VisualTransformation.None,

                readOnly = !passwordNamePressed,
            )
            Icon(
                painter = if (passwordNamePressed)
                    painterResource(id = R.drawable.check)
                else
                    painterResource(id = R.drawable.edit),
                contentDescription = null,
                tint = Green,
                modifier = Modifier
                    .clickable {
                        if (passwordNamePressed) {
                            confirmPasswordChange = true
                        }
                        passwordNamePressed = !passwordNamePressed
                        if (!passwordNamePressed) {
                            newUserPassword = state?.userData?.password ?: ""
                        }
                    }
                    .padding(10.dp)
                    .size(25.dp)
            )


        }

        Row(
            modifier = Modifier.fillMaxWidth()
                .padding(horizontal = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.notification),
                    contentDescription = null,
                    modifier = Modifier
                        .padding(end = 10.dp)
                        .size(25.dp),
                    tint = Green

                )

                Text(
                    text = "Notifications",
                    color = Green,
                    style = ZarahTypography.titleMedium,
                    fontSize = 16.sp
                )
            }
            Row (
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(5.dp)
            ){
                Text(
                    text = "Off",
                    color = Green,
                    style = ZarahTypography.titleMedium,
                    fontSize = 16.sp
                )

                var checked by remember { mutableStateOf(true) }
                Switch(
                    checked = checked,
                    onCheckedChange = {
                        checked = !checked
                    },
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = Beige,
                        uncheckedThumbColor = LightGray,
                        checkedTrackColor = Green,
                        uncheckedTrackColor = Green
                    ),
                    thumbContent = {
                        // This keeps the thumb always same size
                        Box(
                            modifier = Modifier
                                .size(20.dp)
                                .clip(CircleShape)
                                .background(if(checked) Beige else LightGray)


                        )

                    }



                )
                Text(
                    text = "On",
                    color = Green,
                    style = ZarahTypography.titleMedium,
                    fontSize = 16.sp
                )
            }

        }

        Row(
            modifier = Modifier.fillMaxWidth()
                .padding(horizontal = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(5.dp)
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.language),
                    contentDescription = null,
                    modifier = Modifier
                        .padding(end = 10.dp)
                        .size(25.dp),
                    tint = Green

                )

                Text(
                    text = "Preferred Language",
                    color = Green,
                    style = ZarahTypography.titleMedium,
                    fontSize = 16.sp
                )
            }
            Row (
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(5.dp)
            ){
                Text(
                    text = "Ar",
                    color = Green,
                    style = ZarahTypography.titleMedium,
                    fontSize = 16.sp
                )

                var checked by remember { mutableStateOf(true) }
                Switch(
                    checked = checked,
                    onCheckedChange = {
                        checked = !checked
                    },
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = Beige,
                        uncheckedThumbColor = Beige,
                        checkedTrackColor = Green,
                        uncheckedTrackColor = Green
                    ),
                    thumbContent = {
                        // This keeps the thumb always same size
                        Box(
                            modifier = Modifier
                                .size(20.dp)
                                .clip(CircleShape)


                        )

                    }
                )

                Text(
                    text = "En",
                    color = Green,
                    style = ZarahTypography.titleMedium,
                    fontSize = 16.sp
                )
            }

        }

        Box(
            modifier = Modifier
                .padding(bottom = 25.dp)
                .width(300.dp)
                .height(56.dp)
                .clip(RoundedCornerShape(28.dp))
                .background(Beige)
                .border(1.dp, Color(0xFF3A5A40), shape = RoundedCornerShape(28.dp))
                .clickable {
                    logoutPressed=true

                },
            contentAlignment = Alignment.CenterStart
        ) {
            Row(
                modifier = Modifier.fillMaxSize()
                    .padding(12.dp)
                ,
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Icon(
                    painter = painterResource(id = R.drawable.signout),
                    contentDescription = null,
                    modifier = Modifier
                        .padding(end = 10.dp)
                        .size(24.dp),
                    tint = Color(0xFF3A5A40)
                )


                Text(
                    text = "Log Out ?",
                    fontSize = 16.sp,
                    color = Color(0xFF3A5A40),
                    fontWeight = FontWeight.Medium
                )

            }
        }






    }

    if(logoutPressed){
        ConfirmationDialog(
            onDismiss = {
                logoutPressed = false
            },
            onConfirm = {
                onEvent.invoke(UserProfileEvent.LogOut)
                navController?.navigate(SignUp){
                    popUpTo(SignUp) {
                        inclusive = false
                    }

                }
            }
        )
    }

    if (confirmUserNameChange) {
        ConfirmationDialog(
            onDismiss = {
                confirmUserNameChange = false
            },
            onConfirm = {
                onEvent.invoke(UserProfileEvent.UserNameUpdated(newUserName))
                confirmUserNameChange = false
            }
        )

    }
    if (confirmPasswordChange) {
        ConfirmationDialog(
            onDismiss = {
                confirmPasswordChange = false
            },
            onConfirm = {
                onEvent.invoke(UserProfileEvent.PasswordUpdated(newUserPassword))
                confirmPasswordChange = false
            }
        )
    }
}
