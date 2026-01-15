package com.habiba.ui.detailsScreenUi

import android.content.Intent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import com.habiba.core.ui.components.ApplicationHeader
import com.habiba.core.ui.theme.Beige
import com.habiba.core.ui.theme.Green
import com.habiba.core.ui.theme.LightGray
import com.habiba.core.ui.theme.LightGreen
import com.habiba.core.ui.theme.LightOrange
import com.habiba.core.ui.theme.LightPurple
import com.habiba.ui.R
import com.habiba.ui.detailsScreenUi.utilities.toList
import com.habiba.ui.detailsViewModel.DetailState
import com.habiba.ui.detailsViewModel.DetailsEvents
import androidx.core.net.toUri
import com.habiba.ui.detailsViewModel.Options
import com.habiba.ui.shopsList.SharedShopsState

@Composable
fun DetailsScreen(
    state: DetailState = DetailState(),
    onEvent: (DetailsEvents) -> Unit = {},
    navController: NavController,
    fromNearestShop: Boolean = true
) {

    if (state.plantItem != null) {
        Box(
            modifier = Modifier
                .background(Beige)
                .fillMaxSize()
        )
        {

            ApplicationHeader(
                haveBackButton = true,
                onBack = { navController.popBackStack() },
                logoColor = Green,
                navController = navController
            )
            if(fromNearestShop) {
                //potOptions
                Box(
                    modifier = Modifier
                        .align(Alignment.CenterEnd)
                        .padding(top = 100.dp)
                        .width(180.dp),
                ) {
                    //pot colors
                    PotOptions(
                        pot = state.plantItem.potOptions,
                        modifier = Modifier
                            .padding(end = 20.dp)
                            .height(200.dp)
                            .align(Alignment.CenterEnd),
                        onColorClick = { imageUrl ->
                            onEvent(DetailsEvents.ColorClicked(imageUrl))
                        }
                    )
                }
            }

            // plant needed
            LazyColumn(
                modifier = Modifier
                    .padding(top = 105.dp, end = 20.dp)
                    .height(250.dp)
                    .align(Alignment.TopEnd),
                verticalArrangement = Arrangement.spacedBy(5.dp),

                ) {
                item {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(LightGreen)
                            .width(150.dp)
                            .padding(horizontal = 20.dp, vertical = 10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = "Category",
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Normal,
                                color = LightGray,
                            )
                            Text(
                                text = state.plantItem.plant.category.name,
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Bold,
                                color = LightGray
                            )
                        }
                    }
                }

                val careNeedsList = state.plantItem.plant.careNeeds.toList()
                val colors = listOf(LightOrange, LightPurple, LightGreen)

                itemsIndexed(careNeedsList) { index, item ->
                    val title = when (item.title) {
                        "Temperature" -> "Temp."
                        "Fertilization" -> return@itemsIndexed
                        else -> item.title
                    }

                    CareItem(
                        title = item.title,
                        value = item.value,
                        backgroundColor = colors[index % colors.size]
                    )
                }

            }
            //details
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(500.dp)
                    .clip(RoundedCornerShape(topEnd = 50.dp, topStart = 50.dp))
                    .background(Color(0xFF827763).copy(alpha = 0.2f))
                    .align(Alignment.BottomCenter)
                    .padding(top = 100.dp, start = 20.dp, end = 20.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),

                ) {
                // name + quantity
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = state.plantItem.plant.name,
                            fontFamily = FontFamily(Font(com.habiba.core.ui.R.font.comfortaa_medium)),
                            fontSize = 24.sp,
                            color = Green,
                            fontWeight = FontWeight.Bold
                        )
                        if (fromNearestShop) {
                            //quantity
                            QuantitySelector(
                                quantity = state.itemQuantity,
                                onIncrement = {
                                    onEvent(
                                        DetailsEvents.IncrementQuantity(
                                            plantId = state.plantItem.plant.id,
                                            userId = "1"
                                        )
                                    )
                                },
                                onDecrement = {
                                    onEvent(
                                        DetailsEvents.DecrementQuantity(
                                            plantId = state.plantItem.plant.id,
                                            userId = "1"
                                        )
                                    )
                                }
                            )


                        }
                    }

                }
                if (fromNearestShop) {
                    //price
                    item {
                        Row(
                            modifier = Modifier.padding(top = 5.dp)
                        ) {
                            Text(
                                text = state.plantItem.price.value.toString(),
                                fontFamily = FontFamily(Font(com.habiba.core.ui.R.font.comfortaa_medium)),
                                fontSize = 16.sp,
                                color = LightGray,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = state.plantItem.price.currency,
                                fontFamily = FontFamily(Font(com.habiba.core.ui.R.font.comfortaa_medium)),
                                fontSize = 16.sp,
                                color = LightGray,
                                fontWeight = FontWeight.Bold
                            )

                        }
                    }
                }
                //description
                item {
                    ExpandableText(
                        text = state.plantItem.plant.description,
                        modifier = Modifier
                    )
                }
                //guidelines header
                item {
                    Text(
                        text = "Planting GuidLines : ",
                        fontFamily = FontFamily(Font(com.habiba.core.ui.R.font.comfortaa_medium)),
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Green,
                        modifier = Modifier.padding(top = 10.dp)
                    )
                }
                //guidelines
                item {
                    var selectedTab by remember { mutableStateOf("Watering") }
                    Row(modifier = Modifier.offset(x = (-20).dp))
                    {
                        OptionsPanel(
                            optionsList = listOf(
                                "Watering",
                                "Fertilizing",
                                "Pruning",
                                "Lighting"
                            ),
                            currentOption = selectedTab,
                            onOptionClicked = { selectedTab = it }
                        )
                        val wateringLisTips =
                            state.plantItem.plant.howToPlant?.watering?.split(",")
                        val fertilizingLisTips =
                            state.plantItem.plant.howToPlant?.fertilization?.split(",")
                        val pruningLisTips =
                            state.plantItem.plant.howToPlant?.pruning?.split(",")
                        val sunlightLisTips =
                            state.plantItem.plant.howToPlant?.light?.split(",")

                        LazyColumn(
                            modifier = Modifier
                                .padding(start = 25.dp)
                                .heightIn(max = 200.dp),
                            verticalArrangement = Arrangement.spacedBy(2.dp)
                        ) {
                            when (selectedTab) {
                                "Watering" -> {
                                    item {
                                        HowToPlantSection(
                                            description = wateringLisTips ?: emptyList()
                                        )
                                    }
                                }

                                "Fertilizing" -> {
                                    item {
                                        HowToPlantSection(
                                            description = fertilizingLisTips
                                                ?: emptyList()
                                        )
                                    }
                                }

                                "Pruning" -> {
                                    item {
                                        HowToPlantSection(
                                            description = pruningLisTips ?: emptyList()
                                        )
                                    }
                                }

                                "Lighting" -> {
                                    item {
                                        HowToPlantSection(
                                            description = sunlightLisTips ?: emptyList()
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
                //Reviews plants header
                item {
                    Text(
                        text = "Plant Reviews ",
                        fontFamily = FontFamily(Font(com.habiba.core.ui.R.font.comfortaa_medium)),
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = Green,
                        modifier = Modifier.padding(top = 10.dp)
                    )

                }
                //reviews
                item {
                    if (state.plantItem.plant.reviews.isNotEmpty()) {
                        LazyRow {
                            items(state.plantItem.plant.reviews) { review ->
                                PlantReview(
                                    userName = review.userName,
                                    comment = review.comment,
                                    rating = review.rating
                                )
                            }

                        }


                    }
                }
                // contact us in the nearest shop
                if (fromNearestShop) {
                    // contact us
                    item {
                        Box(
                            modifier = Modifier
                                .padding(top = 20.dp)
                                .height(370.dp)
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(topStart = 40.dp, topEnd = 40.dp))
                                .background(Color(0xFFFFFFEF))
                                .padding(24.dp)
                        ) {
                            Column(
                                verticalArrangement = Arrangement.spacedBy(16.dp),
                                horizontalAlignment = Alignment.Start,
                                modifier = Modifier.fillMaxSize()
                            ) {
                                // Title
                                Text(
                                    text = "Contact Us",
                                    fontFamily = FontFamily(Font(com.habiba.core.ui.R.font.comfortaa_medium)),
                                    fontSize = 22.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Green
                                )

                                // Small description
                                Text(
                                    text = "${state.plantItem.shop.name} love to hear from you! Reach us through any of the options below:",
                                    fontSize = 14.sp,
                                    color = Color.DarkGray
                                )

                                // Contact Options
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Image(
                                        painter = painterResource(id = com.habiba.core.ui.R.drawable.gmail),
                                        contentDescription = "Email",
                                        modifier = Modifier.size(22.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        "${state.plantItem.shop.email}",
                                        fontSize = 14.sp,
                                        color = Color.Black
                                    )
                                }

                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Image(
                                        painter = painterResource(id = com.habiba.core.ui.R.drawable.phonecall),
                                        contentDescription = "Phone",
                                        modifier = Modifier.size(22.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text("${state.plantItem.shop.phoneNumber}", fontSize = 14.sp, color = Color.Black)
                                }

                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Image(
                                        painter = painterResource(id = com.habiba.core.ui.R.drawable.map),
                                        contentDescription = "Location",
                                        modifier = Modifier.size(22.dp)
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        "Google maps Location",
                                        fontSize = 14.sp,
                                        color = Color.Black,
                                        modifier = Modifier.clickable {
                                            val uri =
                                                "geo:0,0?q=${state.plantItem.shop.location}".toUri()
                                            val mapIntent = Intent(Intent.ACTION_VIEW, uri)

                                            mapIntent.setPackage("com.google.android.apps.maps")
                                            mapIntent.resolveActivity(navController.context.packageManager)
                                                ?.let {
                                                    navController.context.startActivity(mapIntent)
                                                }

                                        }
                                    )
                                }

                            }
                        }
                    }
                }

                // contact us in the categorical item
                else{
                    item{
                        Text(
                            text = "Places where you can find",
                            fontFamily = FontFamily(Font(com.habiba.core.ui.R.font.comfortaa_medium)),
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = Green,
                            modifier = Modifier.padding(top = 10.dp)
                        )

                        LazyRow(){
                            items(SharedShopsState.shops.value) { shop ->
                                ShopPlantItem(
                                    shopData = shop,
                                    navController = navController
                                )



                            }

                        }
                    }
                }

                }



            AsyncImage(
                model = state.selectedImageUrl,
                contentDescription = null,
                modifier = Modifier
                    .size(350.dp)
                    .offset(y = -(140).dp, x = -(80).dp)
                    .align(Alignment.CenterStart)
            )

            if(fromNearestShop) {
                // buy now or add to cart
                Row(
                    modifier = Modifier
                        .padding(bottom = 20.dp, start = 20.dp, end = 20.dp)
                        .fillMaxWidth()
                        .background(Color(0xFFFFFFEF), shape = RoundedCornerShape(20.dp)) // soft bg
                        .padding(12.dp)
                        .align(Alignment.BottomCenter),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Small cart button
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(Color.Transparent)
                            .clickable { },
                        contentAlignment = Alignment.BottomCenter
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.cart),
                            contentDescription = "Cart",
                            modifier = Modifier.size(35.dp)
                        )
                    }
                    // Column for Price + Buy button
                    Column(
                        modifier = Modifier
                            .weight(1f),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        // Price text
                        Text(
                            text = "Total Price : ${state.itemQuantity * state.plantItem.price.value} ${state.plantItem.price.currency}",
                            color = Color.DarkGray,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(bottom = 8.dp)
                        )

                        // Buy now button
                        Button(
                            onClick = { },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp), // fixed height
                            colors = ButtonDefaults.buttonColors(containerColor = Green),
                            shape = RoundedCornerShape(12.dp),
                            elevation = ButtonDefaults.buttonElevation(defaultElevation = 0.dp)
                        ) {
                            Image(
                                painter = painterResource(id = com.habiba.core.ui.R.drawable.bags),
                                contentDescription = "Buy",
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(Modifier.width(8.dp))
                            Text(
                                text = "BUY NOW",
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }



        }
    }
}





@Composable
fun ExpandableText(
    text: String,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }

    Text(
        text = text,
        fontFamily = FontFamily(Font(com.habiba.core.ui.R.font.comfortaa_medium)),
        fontSize = 16.sp,
        color = LightGray,
        fontWeight = FontWeight.Medium,
        maxLines = if (expanded) Int.MAX_VALUE else 3,
        overflow = TextOverflow.Ellipsis,
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 8.dp)
            .clickable { expanded = !expanded }
    )
}

