package com.example.gametime.presentation.ui.components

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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Preview(showBackground = true)
@Composable
fun PRAppButton(){
    AppButton(onClick = {})
}

@Composable
fun AppButton(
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