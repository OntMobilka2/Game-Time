package com.example.gametime.presentation.navigation

sealed class Routes(

    val route:String
) {
    object SplashScreen : Routes("SplashScreen")

    object OnboardingAll : Routes("OnboardingAll")

    object SignUpScreen : Routes("SignUpScreen")

    object SignInScreen : Routes("SignInScreen")

    object LandingScreen : Routes("LandingScreen")

    object ScheduleScreen : Routes("ScheduleScreen")

    object SideMenu : Routes("SideMenu")

    object ProfileScreen : Routes("ProfileScreen")

}