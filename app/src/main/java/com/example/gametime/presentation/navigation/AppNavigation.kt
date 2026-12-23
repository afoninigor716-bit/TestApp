package com.example.gametime.presentation.navigation

import android.annotation.SuppressLint
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.gametime.presentation.screens.Onboarding.OnboardingPager
import com.example.gametime.presentation.screens.SignUp.SignUpScreen

import com.example.gametime.presentation.screens.splashscreen.SplashScreen

@SuppressLint("ViewModelConstructorInComposable")
@Composable
fun AppNavigation(){

    val navController = rememberNavController()
    NavHost(navController, startDestination = Routes.SplashScreen.route){

        composable(Routes.SplashScreen.route) {
            SplashScreen(
                navController = navController
            )
        }

        composable(Routes.OnboardingPager.route) {
            OnboardingPager(navController)
        }

        composable(Routes.SignUpScreen.route){
            SignUpScreen()
        }

    }
}