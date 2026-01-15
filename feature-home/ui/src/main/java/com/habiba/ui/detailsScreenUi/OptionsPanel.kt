package com.habiba.ui.detailsScreenUi

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.habiba.core.ui.theme.Green
import com.habiba.core.ui.theme.ZarahTypography
import com.habiba.ui.detailsViewModel.DetailsEvents

@Composable
fun OptionsPanel(
    optionsList: List<String>,
    currentOption: String?,
    onOptionClicked: (String) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .height(200.dp),
    ) {
        items(optionsList) { option ->
            if (option == currentOption) {
                SelectedOption(option, onOptionClicked)
            } else {
                UnselectedOption(option, onOptionClicked)
            }
        }
    }
}

@Composable
fun UnselectedOption(
    option: String,
    onOptionClicked: (String) -> Unit = {}
) {
    Box(
        modifier = Modifier
            .padding(4.dp)
            .shadow(
                elevation = 6.dp,
                shape = RoundedCornerShape(
                    topEnd = 24.dp,
                    bottomEnd = 24.dp
                ),
                clip = false
            )
            .background(
                color = Color(0xFFFFFFEF),
                shape = RoundedCornerShape(
                    topEnd = 24.dp,
                    bottomEnd = 24.dp
                )
            )
            .width(140.dp)
            .height(40.dp)
            .clickable { onOptionClicked(option) },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = option,
            style = ZarahTypography.bodyMedium,
            fontSize = 16.sp,
            color = LightGray,
        )
    }
}

@Composable
fun SelectedOption(
    option: String,
    onOptionClicked: (String) -> Unit = {}
) {
    Box(
        modifier = Modifier
            .padding(4.dp)
            .shadow(
                elevation = 6.dp,
                shape = RoundedCornerShape(
                    topEnd = 24.dp,
                    bottomEnd = 24.dp
                ),
                clip = false
            )
            .background(
                color = Color(0xFFF2EEDF),
                shape = RoundedCornerShape(
                    topEnd = 24.dp,
                    bottomEnd = 24.dp
                )
            )
            .width(160.dp)
            .height(40.dp)
            .clickable { onOptionClicked(option) },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = option,
            style = ZarahTypography.bodyLarge,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            color = Green,
        )
    }
}
