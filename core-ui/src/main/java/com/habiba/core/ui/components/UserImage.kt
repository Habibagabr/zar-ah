package com.habiba.core.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.habiba.core.ui.Profile
import com.habiba.core.ui.R
import com.habiba.core.ui.theme.Green

@Composable
fun UserImage(
    backgroundColor: Color = Green,
    navController: NavController? = null,
    userImage: String ?= null
){
    AsyncImage(
        model = userImage ?: R.drawable.user1 ,
        contentDescription = null,
        contentScale = ContentScale.Crop,
        modifier = Modifier
            .clip(CircleShape)
            .shadow(dimensionResource(R.dimen.elevation_shadow))
            .background(backgroundColor)
            .size(dimensionResource(R.dimen.user_image_size))
            .clickable{ navController?.navigate(Profile)},
        alignment = Alignment.Center

    )
}