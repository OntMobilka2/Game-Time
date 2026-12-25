package com.example.gametime.presentation.screens.landingcard.sidemenu

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.gametime.R
import com.example.gametime.presentation.navigation.Routes
import com.example.gametime.presentation.ui.theme.Gold
import com.example.uikit.components.AppLogOut
import com.example.uikit.theme.PinkEnd
import com.example.uikit.theme.PinkGradient
import android.util.Log

/**
 * Реализация экрана SideMenu.
 *
 * Дата создания: 23-12-2026
 * Автор создания: Участник №1
 */

@Composable
fun SideMenu(navController: NavController){
    Column(
        modifier = Modifier.fillMaxSize().padding(top = 168.dp, start = 62.dp, end = 44.dp).verticalScroll(rememberScrollState())
    ){
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            Icon(
                painter = painterResource(R.drawable.close_icon),
                contentDescription = null,
                tint = PinkEnd,
                modifier = Modifier.clickable(
                    onClick = {navController.navigate(Routes.LandingScreen.route)}).align(Alignment.End)
            )

            Spacer(modifier = Modifier.height(21.dp))

            Row(
                verticalAlignment = Alignment.CenterVertically
            ){
                Box(
                    modifier = Modifier.size(56.dp).clip(CircleShape).border(width = 2.dp, brush = PinkGradient, CircleShape)
                ){
                    Image(
                        painter = painterResource(R.drawable.ellipse),
                        contentDescription = null,
                        modifier = Modifier.size(56.dp).clickable(onClick = {})
                    )
                }
                Spacer(modifier = Modifier.width(2.dp))

                Column() {
                    Text(
                        "Stone Stellar",
                        fontSize = 16.sp,
                        fontWeight = FontWeight(700),
                        color = PinkEnd,
                        textAlign = TextAlign.Start
                    )
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ){
                        Icon(
                            painter = painterResource(R.drawable.royal_crown),
                            contentDescription = null,
                            tint = Gold,
                            modifier = Modifier.size(10.dp, 8.dp)
                        )
                        Spacer(modifier = Modifier.width(1.dp))
                        Text(
                            "Gold Player",
                            fontSize = 10.sp,
                            fontWeight = FontWeight(400),
                            color = Gold
                        )
                    }
                }

            }

            Spacer(modifier = Modifier.height(53.dp))

            MenuElement(
                R.drawable.profile,
                "Profile",
                {navController.navigate(Routes.ProfileScreen.route)}
            )

            Spacer(modifier = Modifier.height(34.dp))

            MenuElement(
                R.drawable.schedule_icon,
                "Schedule",
                {navController.navigate(Routes.ScheduleScreen.route)}
            )

            Spacer(modifier = Modifier.height(34.dp))

            MenuElement(
                R.drawable.statistics_icon,
                "Statistics",
                {}
            )

            Spacer(modifier = Modifier.height(34.dp))

            MenuElement(
                R.drawable.location_pin,
                "Discover",
                {}
            )

            Spacer(modifier = Modifier.height(34.dp))

            MenuElement(
                R.drawable.chat,
                "Chat",
                {}
            )

            Spacer(modifier = Modifier.height(34.dp))

            MenuElement(
                R.drawable.language,
                "Change Language",
                {}
            )

            Spacer(modifier = Modifier.height(34.dp))

            MenuElement(
                R.drawable.skin,
                "Change App Skin",
                {}
            )

        }

        Spacer(modifier = Modifier.height(101.dp))

        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ){
            AppLogOut{navController.navigate(Routes.ScheduleScreen.route)}
        }
        }



}

@Composable
fun MenuElement(
    icon: Int,
    title: String,
    onClick:() -> Unit
){
    Row(
        verticalAlignment = Alignment.CenterVertically
    ){
        Icon(
            painter = painterResource(icon),
            contentDescription = null,
            tint = PinkEnd,
            modifier = Modifier.clickable{onClick()}
        )

        Spacer(modifier = Modifier.width(24.dp))

        Text(
            title,
            fontSize = 16.sp,
            fontWeight = FontWeight(400)
        )
    }
}