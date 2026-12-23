package com.example.gametime.presentation.navigation

sealed class Routes(

    val route:String
) {
    object SplashScreen : Routes("SplashScreen")

    object OnboardingPager : Routes("OnboardingAll")

    object SignUpScreen : Routes("SignUpScreen")

}