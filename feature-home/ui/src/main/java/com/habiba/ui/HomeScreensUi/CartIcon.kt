package com.habiba.ui.HomeScreensUi

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.habiba.core.ui.theme.Green
import com.habiba.ui.R

@Composable
fun CartIcon(
    quantity: Int,
    onCartPressed: () -> Unit
) {
    Box(
        modifier = Modifier
            .size(dimensionResource(id = R.dimen.cart_icon_size))
    ) {
        if(quantity==0) {
            // Cart image
            Image(
                painter = painterResource(id = R.drawable.cart),
                contentDescription = "Cart",
                modifier = Modifier.fillMaxSize()
                    .clickable { onCartPressed() }

            )
        }

        // Quantity badge (only if quantity > 0)
        if (quantity > 0) {
            Image(
                painter = painterResource(id = R.drawable.cart),
                contentDescription = "Cart",
                modifier = Modifier.fillMaxSize()

            )
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .size(20.dp) // badge size
                    .offset(y=-(8).dp)
                    .background(Green, shape = CircleShape)
                ,
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = quantity.toString(),
                    color = Color.White,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.align(Alignment.Center)
                )
            }
        }
    }
}
