package com.example.gametime.presentation.screens.splashscreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.gametime.R
import com.example.gametime.presentation.navigation.Routes
import com.example.uikit.theme.PinkGradient
import kotlinx.coroutines.delay

/**
 * экран SplashScreen.
 *
 * Дата создания: 23-12-2026
 * Автор создания: Участник №1
 */

@Composable
fun SplashScreen(
    navController: NavController
){
    LaunchedEffect(Unit) {
        delay(2000L)
        navController.navigate(Routes.OnboardingAll.route){
            popUpTo(Routes.SplashScreen.route){
                inclusive = true
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(PinkGradient)
    ){
        Box(
            modifier = Modifier.fillMaxWidth().padding(top = 274.dp),
            contentAlignment = Alignment.Center
        ){
            Image(
                painter = painterResource(R.drawable.logo),
                contentDescription = null,
                contentScale = ContentScale.FillWidth
            )
        }

        Box(
            modifier = Modifier.align(Alignment.BottomCenter).fillMaxWidth(),
            contentAlignment = Alignment.Center
        ){
            Image(
                painter = painterResource(R.drawable.graphics),
                contentDescription = null,
                contentScale = ContentScale.FillWidth,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}
