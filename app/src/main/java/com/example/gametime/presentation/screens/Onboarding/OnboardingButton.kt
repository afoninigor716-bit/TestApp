package com.example.gametime.presentation.screens.Onboarding

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.layout
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gametime.R
import androidx.compose.ui.graphics.Color
import androidx.navigation.NavController

@Preview(showBackground = true)
@Composable
fun PROnboardingButtonSkip(){
    OnboardingButtonSkip(onClick = {})
}

@Composable
fun OnboardingButtonSkip(
    onClick: () -> Unit
){
    Box(
        modifier = Modifier
            .size(50.dp, 21.dp)
            .clip(RoundedCornerShape(100))
            .fillMaxWidth()
            .clickable{onClick()},
        contentAlignment = Alignment.Center
    ){
        Text("Skip",
            fontSize = 14.sp,
            fontWeight = FontWeight(700),
            color = Color(0xFFFA5075))
    }
}

@Preview(showBackground = true)
@Composable
fun PROnboardingButtonBig(){
    OnboardingButtonBig(onClick = {})
}

@Composable
fun OnboardingButtonBig(
    onClick: () -> Unit
){
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(100))
            .size(210.dp, 58.dp)
            .background(
                brush = Brush.linearGradient(
                    colors = listOf(
                        Color(0xFFFF6480),
                        Color(0xFFF22E63)
                    )
                )
            )
            .fillMaxWidth()
            .clickable{onClick()},
        contentAlignment = Alignment.Center
    ){
        Text("Let's Combat!",
            fontSize = 14.sp,
            fontWeight = FontWeight(700),
            color = Color.White)
    }
}

