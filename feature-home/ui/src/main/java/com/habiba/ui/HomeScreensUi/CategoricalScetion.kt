package com.habiba.ui.HomeScreensUi

import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyHorizontalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.LightGray
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.habiba.core.ui.Details
import com.habiba.core.ui.DetailsCategory
import com.habiba.core.ui.theme.ZarahTypography
import com.habiba.domain.model.PlantItem
import com.habiba.ui.homeScreenViewModel.HomeEvents
import com.habiba.ui.homeScreenViewModel.HomeState




@Composable
fun CategoricalSection(
    state: HomeState,
    onEvent: (HomeEvents) -> Unit,
    navController: androidx.navigation.NavController? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(450.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        CategoryPanel(
            categoryList = state.categoryList,
            currentCategory = state.selectedCategoryId,
            event = onEvent
        )

        LazyHorizontalGrid(
            rows = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxWidth()
                .height(350.dp) // same as parent Row for consistency
        ) {
            items(state.categoricalItems) {
                CategoryItem(
                    plantItem = it,
                    backGroundColor = getBackgroundColor(it.plant.id),
                    onClick = {
                        onEvent(HomeEvents.CategoricalPlantPressed(it))
                        navController?.navigate(DetailsCategory(it.plant.id))
                    },

                )
            }
        }
    }
}

@Composable
fun CategoryItem(
    plantItem: PlantItem?,
    backGroundColor: Color,
    onClick: (() -> Unit)? = null
) {
    if (plantItem != null) {
        Column(
            modifier = Modifier
                .padding(top = 25.dp, end = 5.dp, start = 5.dp)
                .background(
                    color = backGroundColor,
                    shape = RoundedCornerShape(20.dp)
                )
                .width(150.dp)
                .height(180.dp)
                .clickable {
                    Log.d("habibaLog", "Plant ID: ${plantItem.plant.id}")
                    onClick?.invoke()
                },
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            AsyncImage(
                model = plantItem.plant.image,
                contentDescription = null,
                modifier = Modifier
                    .size(120.dp)
                    .offset(y = (-40).dp)
            )

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier.offset(y = (-25).dp)
            ) {
                Text(
                    text = plantItem.plant.name,
                    style = ZarahTypography.bodyLarge,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = Color(0xFF333333),
                )

                Text(
                    text = "See more details",
                    textDecoration = TextDecoration.Underline,
                    style = ZarahTypography.bodyLarge,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp,
                    color = Color(0xFF333333),
                )
            }
        }
    }
}



