package com.habiba.ui.detailsScreenUi

import androidx.compose.foundation.layout.Arrangement.Absolute.spacedBy
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.ParagraphStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextIndent
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.habiba.core.ui.theme.ZarahTypography

@Composable
fun HowToPlantSection(description: List<String>) {
    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        LazyColumn (
            modifier = Modifier.height(200.dp),
            verticalArrangement = spacedBy(8.dp)
        ){
            items(description) { step ->
                Text(
                    text = buildAnnotatedString {
                        withStyle(
                            style = ParagraphStyle(
                                textIndent = TextIndent(restLine = 16.sp) // indent for new lines
                            )
                        ) {
                            append("• ")  // bullet
                            append(step) // actual text
                        }
                    },
                    style = ZarahTypography.bodyMedium,
                    fontSize = 16.sp,
                    color = Color.DarkGray,
                    modifier = Modifier.width(350.dp)
                )
            }


        }

    }
}


