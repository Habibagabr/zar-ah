package com.habiba.ui.searchScreenUi

import HomeSearchBar
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.BlurEffect
import androidx.compose.ui.res.dimensionResource
import androidx.navigation.NavController
import com.habiba.core.ui.components.LogoDesign
import com.habiba.core.ui.components.UserImage
import com.habiba.core.ui.theme.Beige
import com.habiba.core.ui.theme.Green
import com.habiba.ui.R
import com.habiba.ui.homeScreenViewModel.HomeEvents
import com.habiba.ui.homeScreenViewModel.HomeState

@Composable
fun SearchScreenUi(
    navController: NavController,
    state: HomeState = HomeState(),
    onEvent: (HomeEvents) -> Unit = {},
) {
    Column(
        modifier = Modifier.fillMaxSize().background(Beige)
    ) {


        LazyColumn(
            modifier = Modifier.fillMaxSize(),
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
                        ),
                    navController = navController

                )
            }
        }


    }
}