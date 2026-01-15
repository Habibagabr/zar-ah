//package com.habiba.ui.detailsScreenUi
//
//import androidx.compose.foundation.clickable
//import androidx.compose.foundation.layout.Arrangement
//import androidx.compose.foundation.layout.Row
//import androidx.compose.foundation.layout.fillMaxHeight
//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.height
//import androidx.compose.foundation.layout.heightIn
//import androidx.compose.foundation.layout.offset
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.layout.wrapContentHeight
//import androidx.compose.foundation.lazy.LazyColumn
//import androidx.compose.foundation.lazy.LazyRow
//import androidx.compose.foundation.lazy.items
//import androidx.compose.foundation.lazy.itemsIndexed
//import androidx.compose.foundation.shape.RoundedCornerShape
//import androidx.compose.material3.Text
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.getValue
//import androidx.compose.runtime.mutableStateOf
//import androidx.compose.runtime.remember
//import androidx.compose.runtime.setValue
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.draw.clip
//import androidx.compose.ui.text.font.Font
//import androidx.compose.ui.text.font.FontFamily
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.text.style.TextOverflow
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//import com.habiba.core.ui.R
//import com.habiba.core.ui.theme.LightGray
//import com.habiba.core.ui.theme.LightGreen
//import com.habiba.core.ui.theme.LightOrange
//import com.habiba.core.ui.theme.LightPurple
//import com.habiba.domain.model.PlantItem
//import com.habiba.ui.detailsScreenUi.utilities.toList
//
//@Composable
//fun PlantDataDescription(
//    plant: PlantItem,
//) {
//    LazyColumn(
//        modifier = Modifier
//            .padding(start = 10.dp, top = 200.dp)
//            .fillMaxHeight(),
//        verticalArrangement = Arrangement.spacedBy(20.dp),
//        userScrollEnabled = false
//
//
//    ) {
//
//
//
//
//
//        // Care Needs
//        item {
//
//        }
//
//
//        // Tabs (category, How to Plant, Reviews)
//        item
//        {
//            var selectedTab by remember { mutableStateOf("Category") }
//
//            Row(
//                modifier = Modifier.offset(x=(-20).dp),
//
//            ) {
//                OptionsPanel(
//                    optionsList = listOf("Category", "How to Plant", "Reviews"),
//                    currentOption = selectedTab,
//                    onOptionClicked = { selectedTab = it }
//                )
//                when (selectedTab) {
//                    "Category" -> {
//                        Text(
//                            text = plant.plant.category.name,
//                            color = LightGray,
//                            fontWeight = FontWeight.Bold,
//                            fontSize = 18.sp,
//                            modifier = Modifier
//                                .offset(y = 30.dp)
//                                .clip(RoundedCornerShape(20.dp))
//                                .padding(5.dp)
//                        )
//                    }
//                    "How to Plant" ->{
//                        val wateringLisTips= plant.plant.howToPlant?.watering?.split(",")
//                        val fertilizingLisTips= plant.plant.howToPlant?.fertilization?.split(",")
//                        val pruningLisTips= plant.plant.howToPlant?.pruning?.split(",")
//                        val sunlightLisTips= plant.plant.howToPlant?.light?.split(",")
//
//                        LazyColumn(
//                            modifier = Modifier.heightIn(max = 200.dp),
//                            verticalArrangement = Arrangement.spacedBy(2.dp)
//                        ) {
//                            item {
//                                HowToPlantSection(
//                                    title = "Watering",
//                                    description = wateringLisTips ?: emptyList()
//                                )
//                            }
//                            item {
//                                HowToPlantSection(
//                                    title = "Pruning",
//                                    description = pruningLisTips ?: emptyList()
//                                )
//                            }
//                            item {
//                                HowToPlantSection(
//                                    title = "Fertilization",
//                                    description = fertilizingLisTips?: emptyList()
//                                )
//                            }
//                            item{
//                                HowToPlantSection(
//                                    title="Sunlight",
//                                    description = sunlightLisTips?: emptyList()
//                                )
//                            }
//
//
//                        }
//
//
//
//                    }
//
//                    "Reviews" -> {
//                        if (plant.plant.reviews.isNotEmpty()) {
//                            LazyRow {
//                                items(plant.plant.reviews){review->
//                                    PlantReview(
//                                        userName = review.userName,
//                                        comment = review.comment,
//                                        rating = review.rating
//                                    )
//
//                                }
//
//                            }
//
//                        } else {
//                            Text(
//                                text = "No reviews yet",
//                                modifier = Modifier.padding(16.dp)
//                            )
//                        }
//                    }
//                }
//            }
//        }
//    }
//}
//
//
