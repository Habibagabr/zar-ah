import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.habiba.core.ui.Home
import com.habiba.core.ui.SearchScreen
import com.habiba.core.ui.theme.Beige
import com.habiba.ui.R

@Composable
fun HomeSearchBar(
    value: String,
    onValueChange: (String) -> Unit,
    onSearch: () -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = stringResource(R.string.search_placeholder),
    navController: NavController
) {
    Surface(
        modifier = modifier.fillMaxWidth()
            .clickable {
                navController.navigate(SearchScreen) {
                    popUpTo(Home) {
                        inclusive = false
                    }
                    launchSingleTop = true
                }
            },
        shape = RoundedCornerShape(dimensionResource(R.dimen.corner_radius)),
        color = Beige,
        tonalElevation = dimensionResource(R.dimen.elevation_tonal),
        shadowElevation = dimensionResource(R.dimen.elevation_shadow)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
            .padding(
                    start = dimensionResource(R.dimen.search_bar_padding_horizontal),
                    end = dimensionResource(R.dimen.search_bar_padding_horizontal),
                    top = dimensionResource(R.dimen.search_bar_padding_vertical)
                )
                .clickable {
                    navController.navigate(SearchScreen) {
                        popUpTo(Home) {
                            inclusive = false
                        }
                        launchSingleTop = true
                    }
                },
            verticalAlignment = Alignment.CenterVertically
        ) {
            InputField(
                value = value,
                onValueChange = onValueChange,
                placeholder = placeholder,
                onSearch = onSearch,
                navController = navController
            )

            Spacer(modifier = Modifier.width(dimensionResource(R.dimen.search_icon_spacing)))

            Box(
                modifier = Modifier
                    .size(dimensionResource(R.dimen.search_icon_box_size))
                    .clip(CircleShape)
                    .clickable {
                        navController.navigate(SearchScreen){
                            popUpTo(Home){
                                inclusive = true
                            }
                            launchSingleTop = true
                        } },
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Outlined.Search,
                    contentDescription = stringResource(R.string.search_icon_desc),
                    modifier = Modifier.size(dimensionResource(R.dimen.search_icon_size))
                        .clickable {
                            navController.navigate(SearchScreen) {
                                popUpTo(Home) {
                                    inclusive = false
                                }
                                launchSingleTop = true
                            }
                        },
                    tint = colorResource(R.color.search_icon_tint)
                )
            }
        }
    }
}

@Composable
private fun InputField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    onSearch: () -> Unit,
    navController: NavController
) {
    TextField(
        value = value,
        onValueChange = onValueChange,
        singleLine = true,
        textStyle = LocalTextStyle.current.copy(
            fontSize = dimensionResource(R.dimen.search_text_size).value.sp,
            color = colorResource(R.color.search_text_color)
        ),
        placeholder = {
            Text(
                placeholder,
                color = colorResource(R.color.search_placeholder_color),
                fontSize = dimensionResource(R.dimen.search_text_size).value.sp,
                modifier = Modifier.clickable {
                    navController.navigate(SearchScreen) {
                        popUpTo(Home) {
                            inclusive = false
                        }
                        launchSingleTop = true
                    }
                },


                )
        },
        keyboardOptions = KeyboardOptions.Default.copy(
            imeAction = ImeAction.Search
        ),
        keyboardActions = KeyboardActions(onSearch = { onSearch() }),
        modifier = Modifier
            .clickable { navController.navigate(SearchScreen) },
        colors = TextFieldDefaults.colors(
            cursorColor = colorResource(R.color.search_text_color),
            focusedTextColor = colorResource(R.color.search_text_color),
            unfocusedTextColor = colorResource(R.color.search_text_color),
            focusedContainerColor = Color.Transparent,
            unfocusedContainerColor = Color.Transparent,
            disabledContainerColor = Color.Transparent,
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            disabledIndicatorColor = Color.Transparent
        )
    )
}




