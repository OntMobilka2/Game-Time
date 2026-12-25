package com.example.gametime.presentation.navigation

import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.gametime.presentation.screens.Profile.ProfileScreen
import com.example.gametime.presentation.screens.SignIn.SignInScreen
import com.example.gametime.presentation.screens.SignUp.SignUpScreen
import com.example.gametime.presentation.screens.landingcard.LandingScreen
import com.example.gametime.presentation.screens.landingcard.sidemenu.SideMenu
import com.example.gametime.presentation.screens.onboarding.OnboardingAll
import com.example.gametime.presentation.screens.schedule.ScheduleScreen
import com.example.gametime.presentation.screens.splashscreen.SplashScreen

@SuppressLint("ViewModelConstructorInComposable")
@Composable
fun AppNavigation(){
    val navController = rememberNavController()
    NavHost(navController, startDestination = Routes.SplashScreen.route){
        composable(Routes.SplashScreen.route){
            SplashScreen(navController = navController)
        }

        composable(Routes.OnboardingAll.route){
            OnboardingAll(navController = navController)
        }

        composable(Routes.SignUpScreen.route){
            SignUpScreen(navController = navController)
        }

        composable(Routes.SignInScreen.route){
            SignInScreen(navController = navController)
        }

        composable(Routes.LandingScreen.route){
            LandingScreen(navController = navController)
        }

        composable(Routes.ScheduleScreen.route){
            ScheduleScreen(navController = navController)
        }

        composable(Routes.SideMenu.route){
            SideMenu(navController = navController)
        }

        composable(Routes.ProfileScreen.route){
            ProfileScreen(navController = navController)
        }
    }
}