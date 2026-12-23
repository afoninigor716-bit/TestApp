package com.example.gametime.presentation.screens.splashscreen

import android.service.carrier.MessagePdu
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.AlertDialog
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.keepScreenOn
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.gametime.R
import com.example.gametime.presentation.navigation.Routes
import com.example.gametime.presentation.screens.Onboarding.OnboardingPager
import kotlinx.coroutines.delay

@Preview(showBackground = true)
@Composable
fun PRSplashScreen(){

    val navController = rememberNavController()
    SplashScreen(
        navController = navController
        )
}
@Composable
fun SplashScreen(
    navController: NavController
){
    LaunchedEffect(Unit) {
        delay(2000L)
        navController.navigate(Routes.OnboardingPager.route){
            popUpTo(Routes.SplashScreen.route){
                inclusive = true
            }
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(
                        Color(0xFFFF6480),
                        Color(0xFFF22E63)
                    )
                )
            )

    ){
        Box(
            modifier = Modifier.fillMaxWidth().padding(top = 230.dp),
            contentAlignment = Alignment.Center
        ){
            Image(
                painter = painterResource(R.drawable.logo),
                contentDescription = null
            )
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.BottomCenter),
            contentAlignment = Alignment.Center
        ){
            Image(
                painter = painterResource(R.drawable.graphics),
                contentDescription = null
            )
        }
    }
}