package com.example.gametime.presentation.screens.SignUp

import android.media.Image
import android.service.carrier.MessagePdu
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.keepScreenOn
import androidx.compose.ui.layout.layout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.gametime.R
import com.example.gametime.presentation.screens.Onboarding.OnboardingPager
import com.example.gametime.presentation.ui.components.AppButton
import com.example.gametime.presentation.ui.components.AppTextField
import com.example.gametime.presentation.ui.components.AppTextFieldPassword

@Preview(showBackground = true)
@Composable
fun PRSignUpScreen(){
    SignUpScreen()
}

@Composable
fun SignUpScreen(){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 65.dp)
            .padding(horizontal = 27.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ){
        Image(
            painter = painterResource(R.drawable.image_4),
            contentDescription = null,
            modifier = Modifier.size(321.dp, 247.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Column(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 25.dp)
        ){
            Text(
                "Create Account",
                fontSize = 22.sp,
                fontWeight = FontWeight(700),
                color = Color(0xFFFA5075),
                textAlign = TextAlign.Start
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                "Hi, kindly fill in the form to proceed combat",
                fontSize = 12.sp,
                fontWeight = FontWeight(400),
                textAlign = TextAlign.Start
            )

            Spacer(modifier = Modifier.height(37.dp))

            AppTextField(
                "Full Name",
                "",
                onValueChange = {}
            )

            Spacer(modifier = Modifier.height(24.dp))

            AppTextField(
                "User Name",
                "",
                onValueChange = {}
            )

            Spacer(modifier = Modifier.height(24.dp))

            AppTextField(
                "Phone",
                "",
                onValueChange = {}
            )

            Spacer(modifier = Modifier.height(24.dp))

            AppTextField(
                "Email",
                "",
                onValueChange = {}
            )

            Spacer(modifier = Modifier.height(24.dp))

            AppTextFieldPassword(
                "Password",
                "",
                onValueChange = {}
            )

            Spacer(modifier = Modifier.height(24.dp))

            AppTextFieldPassword(
                "Confirm Password",
                "",
                onValueChange = {}
            )

        }


        Spacer(modifier = Modifier.height(44.dp))

        AppButton(onClick = {})

    }
}