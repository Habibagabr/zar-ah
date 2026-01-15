package com.habiba.ui.cartScreenUi

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextAlign
import androidx.navigation.NavController
import com.habiba.core.ui.Home
import com.habiba.core.ui.components.ApplicationHeader
import com.habiba.core.ui.components.ConfirmationDialog
import com.habiba.core.ui.components.SuccessDialog
import com.habiba.core.ui.theme.Green
import com.habiba.core.ui.theme.ZarahTypography
import com.habiba.ui.cartScreenViewModel.CartScreenEvents
import com.habiba.ui.cartScreenViewModel.CartScreenState

@Composable
fun CartScreenUi(
    state: CartScreenState,
    onEvent: (CartScreenEvents) -> Unit,
    navController: NavController
) {
    var showConfirm by remember { mutableStateOf(false) }
    var showSuccess by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFFEEA))
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(start = 10.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.Start
        ) {
            // Header
            ApplicationHeader(
                haveBackButton = true,
                onBack = {
                    navController.navigate(Home) {
                        popUpTo(Home) { inclusive = true }
                    }
                },
                logoColor = Green,
                navController = navController
            )


            if (state.cartItems.isNotEmpty()) {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(24.dp),
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(start = 10.dp, end = 10.dp, bottom = 100.dp) // space for checkout button
                ) {
                    item{
                        // Title
                        Text(
                            text = "My Cart",
                            fontSize = 26.sp,
                            fontWeight = FontWeight.Bold,
                            color = Green
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                    }
                    itemsIndexed(state.cartItems) { index, item ->
                        CartItem(
                            name = item.plantName,
                            quantity = item.quantity,
                            price = item.unitPrice * item.quantity,
                            cardColor = Green,
                            imageRes = item.plantImage,
                            onIncrement = { onEvent(CartScreenEvents.IncrementItem(item)) },
                            onDecrement = { onEvent(CartScreenEvents.DecrementItem(item)) },
                            reversed = index % 2 == 1
                        )
                    }
                }
            } else {
                // Show animation when cart is empty

                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                ) {
                    Text(
                        text = "An empty cart doesn’t bloom—add some plants to make it full!",
                        style = ZarahTypography.titleLarge,
                        fontSize = 24.sp ,
                        fontWeight = FontWeight.Bold,
                        fontFamily = FontFamily.SansSerif,
                        color = Green,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(16.dp)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    CartAnimation()
                }
            }
        }

        // Checkout button (fixed at bottom)
        if (state.cartItems.isNotEmpty()) {
            CheckoutButton(
                onCheckout = { showConfirm = true },
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 8.dp)
            )
        }

        // Confirmation dialog
        if (showConfirm) {
            ConfirmationDialog(
                onDismiss = { showConfirm = false },
                onConfirm = {
                    showConfirm = false
                    showSuccess = true
                    onEvent(CartScreenEvents.Checkout)
                }
            )
        }

        // Success dialog
        if (showSuccess) {
            SuccessDialog(onDismiss = { showSuccess = false })
        }
    }
}
