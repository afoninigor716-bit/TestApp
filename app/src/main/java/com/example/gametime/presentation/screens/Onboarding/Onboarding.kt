package com.example.gametime.presentation.screens.Onboarding

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.gametime.R

@Preview(showBackground = true)
@Composable
fun PROnboarding(){
    Onboarding(
        R.drawable.image_1,
        "Get Paid! Playing Video Game",
        "Earn points and real cash when you win a battle with no delay in cashing out"
    ){
        OnboardingButtonSkip(onClick = {})
    }
}


@Composable
fun Onboarding(
    image: Int,
    title: String,
    text: String,
    button: @Composable () -> Unit
){
    Column(
        modifier = Modifier.fillMaxSize().padding(top = 164.dp).padding(horizontal = 80.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Image(
            painter = painterResource(image),
            contentDescription = null,
            modifier = Modifier.size(327.dp, 232.dp)
        )

        Spacer(modifier = Modifier.height(35.dp))

        Text(
            title,
            fontSize = 24.sp,
            fontWeight = FontWeight(700),
            color = Color(0xFFFA5075),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(36.dp))

        Text(
            text,
            fontSize = 14.sp,
            fontWeight = FontWeight(400),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(63.dp))

        button()





    }
}