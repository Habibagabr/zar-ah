package com.habiba.core.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.habiba.core.ui.theme.Beige
import com.habiba.core.ui.theme.Green

@Composable
fun SuccessDialog(onDismiss: () -> Unit ) {
    androidx.compose.ui.window.Dialog(onDismissRequest = onDismiss) {
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(20.dp))
                .background(Green)
                .padding(30.dp)
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text("✔", fontSize = 40.sp, color = Beige)

                Text(
                    text = "Task Completed!",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Beige
                )

                Text(
                    "Your action was successful",
                    fontSize = 14.sp,
                    color = Beige
                )
            }
        }
    }
}
