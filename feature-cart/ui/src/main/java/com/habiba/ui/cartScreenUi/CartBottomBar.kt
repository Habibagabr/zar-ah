package com.habiba.ui.cartScreenUi

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.habiba.core.ui.theme.Beige
import com.habiba.ui.R

@Composable
fun CheckoutButton(
    modifier: Modifier = Modifier,
    onCheckout: () -> Unit
) {
    Box(
        modifier = modifier
            .padding(bottom = 25.dp)
            .width(300.dp)
            .height(56.dp)
            .clip(RoundedCornerShape(28.dp))
            .background(Beige)
            .border(1.dp, Color(0xFF3A5A40), shape = RoundedCornerShape(28.dp))
            .clickable { onCheckout() },
        contentAlignment = Alignment.CenterStart
    ) {
        Row(
            modifier = Modifier.fillMaxSize()
                .padding(12.dp)
            ,
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {

            Text(
                text = "What about checkout ?",
                fontSize = 16.sp,
                color = Color(0xFF3A5A40),
                fontWeight = FontWeight.Medium
            )
            Image(
                painter = painterResource(id = R.drawable.tulips),
                contentDescription = null,
                modifier = Modifier.size(24.dp)
            )

        }
    }
}
