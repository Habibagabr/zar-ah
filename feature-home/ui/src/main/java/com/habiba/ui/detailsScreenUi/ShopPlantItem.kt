package com.habiba.ui.detailsScreenUi

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight.Companion.Bold
import androidx.compose.ui.text.font.FontWeight.Companion.Normal
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.habiba.core.ui.Details
import com.habiba.core.ui.theme.LightGray
import com.habiba.core.ui.theme.ZarahTypography
import com.habiba.domain.model.ShopPlant
import com.habiba.ui.R

@Composable
fun ShopPlantItem(
    shopData: ShopPlant,
    navController: NavController,
) {
    Column(
        modifier = Modifier.padding(
            horizontal = 8.dp,
            vertical = 12.dp
        )
            .width(300.dp)
            .clip(RoundedCornerShape(20.dp))
            .background(color = Color(0xFFFFFFEF))
            .padding(16.dp)
            .clickable {
                navController.navigate(Details(shopData.plant.id))
            },
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(10.dp)

    ) {
        Text(
            text = shopData.shop.name,
            color = LightGray,
            fontSize = 16.sp,
            fontWeight = Bold
        )

        // pots
        if(shopData.potOption.isNotEmpty()) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Available Pots : ",
                    color = LightGray,
                    fontSize = 16.sp,
                    fontWeight = Normal
                )
                PotOptions(
                    pot = shopData.potOption,
                    onColorClick = {},
                    modifier = Modifier
                        .padding(end = 20.dp),
                )
            }
        }
        // phone number
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "phone number : ",
                color = LightGray,
                fontSize = 16.sp,
                fontWeight = Normal
            )
            Text(
                text = shopData.shop.phoneNumber ?: "no phone number available",
                color = LightGray,
                fontSize = 16.sp,
                fontWeight = Normal
            )

        }


        // price
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = "price : ",
                color = LightGray,
                fontSize = 16.sp,
                fontWeight = Normal
            )
            Text(
                text = shopData.plantPrice.value.toString() + shopData.plantPrice.currency,
                color = LightGray,
                fontSize = 16.sp,
                fontWeight = Normal
            )
        }

        //address
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row {
                    Image(
                        painter = painterResource(id = R.drawable.gps),
                        contentDescription = null,
                        modifier = Modifier.size(dimensionResource(id = R.dimen.gps_icon_size))
                    )
                    Column {
                        Text(
                            text = "Google maps location",
                            style = ZarahTypography.bodySmall,
                            fontSize = 14.sp,
                            fontWeight = Bold,
                            textDecoration = TextDecoration.Underline,
                            color = Color(0XFF2B2D30),
                            modifier = Modifier.padding(bottom = 4.dp)
                        )
                        Text(
                            text = "${shopData.distanceInKm} km far",
                            style = ZarahTypography.bodySmall,
                            fontSize = 14.sp,
                            color = Color(0XFF2B2D30),
                        )
                    }
                }
                Text(
                    text = ">>",
                    style = ZarahTypography.titleMedium,
                    color = Color(0XFF2B2D30),
                )


            }


        }

    }
}