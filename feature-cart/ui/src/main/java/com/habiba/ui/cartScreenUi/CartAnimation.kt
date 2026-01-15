package com.habiba.ui.cartScreenUi

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.habiba.ui.R

@Composable
fun CartAnimation(){
    val xPosition = remember{Animatable(-180f)}

    LaunchedEffect(Unit) {
        xPosition.animateTo(
            targetValue = 80f,
            animationSpec = tween(
                durationMillis = 2000,
                easing = LinearOutSlowInEasing
            )
        )
    }

    Image(
        painter = painterResource(id = R.drawable.wheel),
        contentDescription = "Moving image",
        modifier = Modifier
            .size(200.dp)
            .offset(xPosition.value.toInt().dp)
    )

}