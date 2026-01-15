package com.habiba.ui.HomeScreensUi

import HomeSearchBar
import android.telecom.Call
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.NavigationBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.habiba.core.ui.Details
import com.habiba.core.ui.Home
import com.habiba.core.ui.SearchScreen
import com.habiba.core.ui.components.LogoDesign
import com.habiba.core.ui.components.NavBottomBar
import com.habiba.core.ui.components.SuccessToast
import com.habiba.core.ui.components.UserImage
import com.habiba.core.ui.theme.Green
import com.habiba.ui.R
import com.habiba.ui.detailsScreenUi.DetailsScreen
import com.habiba.ui.detailsScreenUi.QuantitySelector
import com.habiba.ui.homeScreenViewModel.HomeEvents
import com.habiba.ui.homeScreenViewModel.HomeState
import kotlinx.coroutines.delay

@Composable
fun HomeScreenUi(
    state: HomeState = HomeState(),
    onEvent: (HomeEvents) -> Unit = {},
    modifier: Modifier,
    navController: NavController,
) {
    var showCartDialog by remember { mutableStateOf(false) }

    Box(
        modifier = Modifier.fillMaxSize(),
    ) {
        LazyColumn(
            modifier = modifier,
            verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.small_column_padding)),
        ) {

            // Top Row: Logo + User Image
            item {
                Row(
                    modifier = Modifier
                        .padding(
                            top = dimensionResource(R.dimen.small_column_padding),
                            start = dimensionResource(R.dimen.horizontal_main_padding),
                            end = dimensionResource(R.dimen.horizontal_main_padding)

                        )
                        .fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    LogoDesign(
                        color = Green,
                        logoModifier = Modifier,
                    )
                    UserImage(
                        navController = navController,
                        userImage = state.userData?.userImage
                    )
                }
            }

            // Search Bar
            item {
                HomeSearchBar(
                    value = "",
                    onValueChange = {},
                    onSearch = {},
                    modifier = Modifier.fillMaxWidth()
                        .padding(
                            start = dimensionResource(R.dimen.horizontal_main_padding),
                            end = dimensionResource(R.dimen.horizontal_main_padding)
                        ).clickable {
                            navController.navigate(SearchScreen){
                                popUpTo(Home){
                                    inclusive = false
                                }
                                launchSingleTop = true
                            } },
                    navController = navController

                )
            }

            // Random Plant Card
            item {
                RandomPlantItem(
                    state = state,
                    onEvent = onEvent,
                    modifier = Modifier.fillMaxWidth()
                        .padding(
                            start = dimensionResource(R.dimen.horizontal_main_padding),
                            end = dimensionResource(R.dimen.horizontal_main_padding)
                        )
                        .clip(RoundedCornerShape(dimensionResource(R.dimen.corner_radius)))

                )
            }

            // Nearest Shops Heading
            item {
                Headers(
                    heading = stringResource(R.string.nearest_shops_heading),
                    modifier = Modifier.padding(
                        start = dimensionResource(R.dimen.horizontal_main_padding)
                    )
                )
            }

            // Nearest Shops Horizontal Scroll
            item  {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.medium_padding)),
                    modifier = Modifier.fillMaxWidth()
                        .padding(
                            start = dimensionResource(R.dimen.horizontal_main_padding),
                            end = dimensionResource(R.dimen.horizontal_main_padding)
                        )

                ) {
                    items(state.nearestItems) { plantItem ->
                        NearestShopItem(
                            plantItem = plantItem,
                            modifier = Modifier.width(dimensionResource(R.dimen.nearest_shop_card_width)),
                            onItemClick = {
                                Log.d("habibaLog", "Plant ID: ${plantItem.plant.id}")
                                navController.navigate(Details(plantItem.plant.id))
                            },
                            onCartPressed = {
                                onEvent(HomeEvents.AddToCart(plantItem))
                                plantItem.quantityInTheCart=1
                                showCartDialog = true

                            }


                        )
                    }
                }
            }
            item {
                Headers(
                    heading = stringResource(R.string.categorical_plants_heading),
                    modifier = Modifier.padding(
                        start = dimensionResource(R.dimen.horizontal_main_padding)
                    )
                )
            }
            item {
                CategoricalSection(
                    state = state,
                    onEvent = onEvent,
                    navController = navController
                )
            }
        }

            NavBottomBar(
                navController = navController,
                modifier = Modifier
                    .height(75.dp)
                    .width(350.dp)
                    .align(Alignment.BottomCenter)
                    .padding(bottom = 16.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(Green)
                    .padding(horizontal = 10.dp)




            )


        }
        if (showCartDialog) {
            LaunchedEffect(Unit) {
                delay(2000) // auto dismiss after 2s
                showCartDialog = false
            }

            Box(
                modifier = Modifier
                    .padding(bottom = 40.dp),
                contentAlignment = Alignment.BottomCenter
            ) {
                SuccessToast(message = "🛒 Added to Cart successfully!")
            }
        }

    }


