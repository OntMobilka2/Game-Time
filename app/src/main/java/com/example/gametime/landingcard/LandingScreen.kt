package com.example.gametime.landingcard

import android.service.carrier.MessagePdu
import com.example.gametime.R
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.gametime.navigation.Routes
import com.example.uikit.components.AppCard

@Composable
fun LandingScreen(
    navController: NavController
){
    Scaffold(
        topBar = {},
        bottomBar = {}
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
                {}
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