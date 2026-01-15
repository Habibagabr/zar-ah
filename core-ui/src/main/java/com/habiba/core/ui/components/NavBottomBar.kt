package com.habiba.core.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.habiba.core.ui.*
import com.habiba.core.ui.theme.Beige
import com.habiba.core.ui.theme.Green
import com.habiba.core.ui.R

data class BottomNavItem(
    val icon: Int,
    val clickedIcon:Int
)

@Composable
fun NavBottomBar(
    navController: NavController,
    modifier: Modifier = Modifier
) {

    val items =mapOf(
        Home to BottomNavItem(R.drawable.home,R.drawable.homeclicked),
        Camera to BottomNavItem(R.drawable.camera,R.drawable.cameraclicked),
        Cart to BottomNavItem(R.drawable.navcart,R.drawable.cartclicked),
        Watering to BottomNavItem(R.drawable.watering,R.drawable.waterclicked),
        ChatBot to BottomNavItem(R.drawable.chatbot,R.drawable.chatbotclicked),
    )
    val routes = listOf(
        Home ,
       Camera ,
       Cart ,
       Watering ,
       ChatBot
    )
    var selected: Any? by remember { mutableStateOf(routes[0]) }


    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        items.forEach { (key, value) ->

            Box(
                modifier = Modifier
                    .weight(1f)
                    .clickable {
                        navController.navigate(key) {
                            launchSingleTop = true
                            restoreState = true
                            popUpTo(key) {
                                saveState = true
                            }
                            selected = routes.find { it == key }

                        }
                    },
                contentAlignment = Alignment.Center
            ) {
                if(selected == key){
                    Image(
                        painter = painterResource(id = R.drawable.flower),
                        contentDescription = null,
                        modifier =Modifier.size( 40.dp)
                    )
                    Image(
                        painter = painterResource(id = value.clickedIcon),
                        contentDescription = null,
                        modifier =  if(key == Watering || key == ChatBot) Modifier.size( 26.dp ) else Modifier.size( 20.dp)
                    )
                }
                else{
                    Image(
                        painter = painterResource(id = value.icon),
                        contentDescription = null,
                        modifier =  if(key == Watering || key == ChatBot) Modifier.size( 26.dp) else Modifier.size( 22.dp)
                    )

                }

            }
        }
    }
}


//@Preview
//@Composable
//fun NavBottomBarPreview() {
//    NavBottomBar(
//        navController = NavController(LocalContext.current)
//    )
//}
