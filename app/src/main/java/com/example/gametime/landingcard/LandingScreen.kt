package com.example.gametime.landingcard

import android.service.carrier.MessagePdu
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import com.example.gametime.R
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.modifier.modifierLocalConsumer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.util.sparseArrayOf
import androidx.navigation.NavController
import com.example.gametime.navigation.Routes
import com.example.gametime.ui.theme.other_components.BottomBar
import com.example.uikit.components.AppCard
import com.example.uikit.theme.PinkEnd
import com.example.uikit.theme.PinkGradient

@Composable
fun LandingScreen(
    navController: NavController
){
    Scaffold(
        topBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 27.dp)
                    .padding(top = 62.dp, bottom = 35.dp),
                contentAlignment = Alignment.CenterEnd
            ){
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ){
                    Icon(
                        painter = painterResource(R.drawable.hamburger),
                        contentDescription = null,
                        tint = PinkEnd,
                        modifier = Modifier.clickable(onClick = {navController.navigate(Routes.SideMenu.route)})
                    )
                    Spacer(Modifier.weight(1F))
                    Box(
                        modifier = Modifier.size(22.dp).clip(CircleShape).border(width = 1.dp, brush = PinkGradient, CircleShape)
                    ){
                        Image(
                            painter = painterResource(R.drawable.ellipse),
                            contentDescription = null,
                            modifier = Modifier.size(22.dp).clickable(onClick = {})
                        )
                    }
                    Spacer(modifier = Modifier.width(2.dp))

                    Text(
                        "Stone Stellar",
                        fontSize = 10.sp,
                        fontWeight = FontWeight(400)
                    )
                }
            }
        },
        bottomBar = {
            BottomBar(navController)
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
        ){
            AppCard(
                "Schedule",
                "Easily schedule event/games\n" +
                        "then find like minded players for battle. You up for it?",
                R.drawable.image_6,
                R.drawable.forward_arrow,
                {navController.navigate(Routes.ScheduleScreen.route)}
            )

            Spacer(modifier = Modifier.height(8.dp))

            AppCard(
                "Statistics",
                "All data from previous and \n" +
                        "upcoming games can be found here ",
                R.drawable.image_7,
                R.drawable.forward_arrow,
                {}
            )

            Spacer(modifier = Modifier.height(8.dp))

            AppCard(
                "Discover Combats",
                "Find out what’s new and compete among players with new challenges and earn cash with game points ",
                R.drawable.image_8,
                R.drawable.forward_arrow,
                {}
            )

            Spacer(modifier = Modifier.height(8.dp))

            AppCard(
                "Message Players",
                "Found the profile of a player\n" +
                        "that interests you? Start a\n" +
                        "conversation",
                R.drawable.image_9,
                R.drawable.forward_arrow,
                {}
            )
        }
    }
}