package com.habiba.ui.HomeScreensUi

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.habiba.core.ui.theme.Green
import com.habiba.core.ui.theme.ZarahTypography
import com.habiba.ui.R

@Composable
fun Headers(
    heading: String,
    modifier: Modifier
) {
        Text(
            text = heading,
            color = Green,
            modifier = modifier,
            style = ZarahTypography.headlineMedium,
            fontSize = dimensionResource(R.dimen.heading_text_size).value.sp,
            fontWeight = FontWeight(800),
            maxLines = 1
        )

}

@Preview
@Composable
fun HeadersPreview() {
    Headers(
        heading = stringResource(R.string.nearest_shops_heading),
        modifier = Modifier.padding(
            start = dimensionResource(R.dimen.horizontal_main_padding)
        )
    )
}