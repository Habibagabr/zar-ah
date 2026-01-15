package com.habiba.ui.HomeScreensUi

import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.habiba.core.ui.theme.ZarahTypography
import com.habiba.domain.model.PlantItem
import com.habiba.ui.R
import androidx.core.graphics.toColorInt
import com.habiba.core.ui.theme.LightBeige
import com.habiba.core.ui.theme.LightGreen
import com.habiba.core.ui.theme.LightOrange
import com.habiba.core.ui.theme.LightPink
import com.habiba.core.ui.theme.LightPurple
import com.habiba.ui.detailsScreenUi.QuantitySelector

val backgroundColorList =arrayOf(
    LightGreen,
    LightPurple,
    LightBeige,
    LightPink,
    LightOrange,

    )

private val plantColorMap = mutableMapOf<String, Color>()

fun getBackgroundColor(plantId: String): Color {
    return plantColorMap.getOrPut(plantId) {
        val color = backgroundColorList[plantColorMap.size % backgroundColorList.size]
        color
    }
}

@Composable
fun NearestShopItem(
    plantItem: PlantItem,
    modifier: Modifier = Modifier,
    onItemClick: () -> Unit,
    onCartPressed: () -> Unit
) {
    Column(
        modifier = modifier
            .width(dimensionResource(id = R.dimen.shop_item_width))
            .background(
                color = getBackgroundColor(plantItem.plant.id),
                shape = RoundedCornerShape(dimensionResource(id = R.dimen.shop_item_corner_radius))
            )
            .padding(dimensionResource(id = R.dimen.shop_item_padding))
            .clickable { onItemClick() },
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            modifier = Modifier.fillMaxSize()
        ) {
            AsyncImage(
                model = plantItem.plant.image,
                contentDescription = null,
                contentScale = ContentScale.FillBounds,
                modifier = Modifier
                    .width(dimensionResource(id = R.dimen.plant_image_width))
                    .height(dimensionResource(id = R.dimen.plant_image_height))
            )

            Column(
                verticalArrangement = Arrangement.spacedBy(
                    dimensionResource(id = R.dimen.vertical_spacing)
                ),
                modifier = Modifier.padding(top = dimensionResource(id = R.dimen.vertical_spacing))
            ) {
                Row(
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = if(plantItem.plant.name.length>15) plantItem.plant.name.substring(0,15)+"..." else plantItem.plant.name,
                        color = Color(0XFF2B2D30),
                        style = ZarahTypography.bodyLarge,
                        fontSize = 20.sp,
                    )
                    CartIcon(
                        quantity = plantItem.quantityInTheCart,
                        onCartPressed = {onCartPressed()},
                    )
                }

                // Description
                Text(
                    text = plantItem.plant.description,
                    style = ZarahTypography.bodySmall,
                    fontSize = 14.sp,
                    maxLines = 2,
                    color = Color(0XFF2B2D30),
                    overflow = TextOverflow.Ellipsis,
                )

                LazyRow(
                    modifier = Modifier.height(dimensionResource(id = R.dimen.color_row_height)),
                    horizontalArrangement = Arrangement.spacedBy(5.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    items(plantItem.potOptions) { potOption ->
                        Box(
                            modifier = Modifier
                                .size(dimensionResource(id = R.dimen.color_circle_size))
                                .clip(CircleShape)
                                .background(Color(potOption.color.toColorInt()))
                        )
                    }
                }
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = "$${plantItem.price.value} ${plantItem.price.currency}",
                    style = ZarahTypography.titleMedium,
                    color = Color(0XFF2B2D30))
                Row{
                    Image(
                        painter = painterResource(id = R.drawable.gps),
                        contentDescription = null,
                        modifier = Modifier.size(dimensionResource(id = R.dimen.gps_icon_size))
                    )
                    Column {
                        Text(
                            text = if(plantItem.shop.name.length>15) plantItem.shop.name.substring(0,15)+"..." else plantItem.shop.name,
                            style = ZarahTypography.bodySmall,
                            fontSize = 14.sp,
                            color = Color(0XFF2B2D30)
                        )
                        Text(
                            text = "${plantItem.distanceKm} km far",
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
