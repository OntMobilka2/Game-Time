package com.example.gametime.navigation

import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.gametime.SignIn.SignInScreen
import com.example.gametime.SignUp.SignUpScreen
import com.example.gametime.landingcard.LandingScreen
import com.example.gametime.landingcard.sidemenu.SideMenu
import com.example.gametime.onboarding.OnboardingAll
import com.example.gametime.schedule.ScheduleScreen
import com.example.gametime.splashscreen.SplashScreen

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
    }
}