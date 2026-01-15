package com.habiba.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.habiba.core.ui.theme.Beige
import com.habiba.core.ui.theme.Green
import com.habiba.core.ui.theme.LightGray
import com.habiba.ui.R

@Composable
fun InputFields(
    modifier: Modifier = Modifier,
    label: String,
    placeholder: String,
    value: String?,
    onValueChange: (String) -> Unit,
    errorText: String? = null,
) {
    Column(modifier = modifier) {
        OutlinedTextField(
            value = value ?:"",
            onValueChange = onValueChange,
            label = { Text(label) },
            placeholder = { Text(placeholder) },
            singleLine = true,
            isError = !errorText.isNullOrBlank(),
            modifier = Modifier
                .width(350.dp)
                .clip(RoundedCornerShape(15.dp))
                .padding(horizontal = 10.dp)
            ,
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Green,
                unfocusedTextColor = Green,
                focusedBorderColor = Green,
                unfocusedBorderColor = Green,
                errorBorderColor =  Color.Red.copy(alpha = 0.5f),
                errorLabelColor =  Color.Red.copy(alpha = 0.3f),
                errorTextColor =  Color.Red.copy(alpha = 0.5f),
                focusedLabelColor = Green,
                unfocusedPlaceholderColor=Beige,
                focusedPlaceholderColor=Beige,
                unfocusedLabelColor = LightGray.copy(alpha = 0.5f),


            )

        )
        if (!errorText.isNullOrBlank()) {
            Text(
                text = errorText,
                color = Color.Red,
                style = MaterialTheme.typography.labelSmall,
                modifier = Modifier.padding(top = 2.dp)
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp),

                )
        }
    }
}

@Composable
fun PasswordInputField(
    modifier: Modifier = Modifier,
    label: String?=null,
    placeholder: String?=null,
    value: String?,
    onValueChange: (String) -> Unit,
    errorText: String? = null,
) {
    var isPasswordVisible by remember { mutableStateOf(false) }

    Column(modifier = modifier) {
        OutlinedTextField(
            value = value?:"",
            onValueChange = onValueChange,
            label = { Text(label?:"") },
            placeholder = { Text(placeholder?:"") },
            singleLine = true,
            isError = !errorText.isNullOrBlank(),
            modifier = Modifier
                .width(350.dp)
                .clip(RoundedCornerShape(15.dp))
                .padding(horizontal = 10.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = Green,
                unfocusedTextColor = Green,
                focusedBorderColor = Green,
                unfocusedBorderColor = Green,
                errorBorderColor = Color.Red.copy(alpha = 0.5f),
                errorTextColor =  Color.Red.copy(alpha = 0.5f),
                errorLabelColor =  Color.Red.copy(alpha = 0.3f),
                focusedLabelColor = Green,
                unfocusedPlaceholderColor=Beige,
                focusedPlaceholderColor=Beige,
                unfocusedLabelColor = LightGray.copy(alpha = 0.5f),
                ),
            trailingIcon = {
                Icon(
                    painter =  if (isPasswordVisible==false) painterResource(id = R.drawable.unvisiblepassword) else painterResource(id = R.drawable.visiblepassword),
                    modifier = Modifier.padding(end = 10.dp)
                        .clickable { isPasswordVisible = !isPasswordVisible },
                    contentDescription = null,
                    tint = LightGray,
            )
            },
            visualTransformation = if(isPasswordVisible==false) PasswordVisualTransformation() else VisualTransformation.None,


            )
        if (!errorText.isNullOrBlank()) {
            Text(
                text = errorText,
                color =  Color.Red,
                style = MaterialTheme.typography.labelSmall,
                modifier = Modifier.padding(top = 2.dp)
                    .fillMaxWidth()
                    .padding(horizontal = 10.dp),

                )
        }
    }
}

