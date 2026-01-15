package com.habiba.ui.cartScreenUi

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

@Composable
fun CartItem(
    name: String,
    quantity: Int,
    price: Double,
    cardColor: Color,
    imageRes: String,
    reversed: Boolean,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (reversed) {
            ImageSection(imageRes)
            Spacer(modifier = Modifier.width(16.dp))
            CardSection(name, quantity, price, cardColor , onIncrement , onDecrement)
        } else {
            CardSection(name, quantity, price, cardColor, onIncrement, onDecrement)
            Spacer(modifier = Modifier.width(16.dp))
            ImageSection(imageRes)
        }
    }
}

@Composable
fun ImageSection(imageRes: String) {
    AsyncImage(
        model = imageRes,
        contentDescription = null,
        modifier = Modifier.size(150.dp)
    )
}

@Composable
fun CircleButton(
    symbol: String,
    onClick: () -> Unit
) {
    Surface(
        modifier = Modifier
            .size(25.dp)
            .clip(CircleShape)
            .clickable {
                onClick()
            },
        color = Color.White
    ) {
        Box(contentAlignment = Alignment.Center) {
            Text(
                text = symbol,
                color = Color(0xFF3A5A40),
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )
        }
    }
}

