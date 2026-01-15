package com.habiba.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.zIndex
import com.habiba.ui.R

@Composable
fun AuthSideImage(){
    Image(
        painter = painterResource(id = R.drawable.auth_side_image),
        contentDescription = null,
        modifier = Modifier
            .offset(
                x= dimensionResource(R.dimen.right_side_image_offset),
                y = -(dimensionResource(R.dimen.top_side_image_offset))
            )
            .zIndex(2f)
            .size(dimensionResource(R.dimen.side_image_size))
    )

}

