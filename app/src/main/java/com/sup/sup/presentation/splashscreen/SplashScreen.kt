package com.sup.sup.presentation.splashscreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.sup.sup.R
import com.sup.sup.presentation.navigation.Routes
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(Navcontroller: NavController) {
    LaunchedEffect(Unit) {

        delay(1000)

        Navcontroller.navigate(
            Routes.WelcomeScreen
        ) {
            popUpTo<Routes.SplashScreen> {
                inclusive = true
            }
        }
    }
    Box(
        modifier = Modifier.fillMaxSize()
    ) {

        // Center Logo
        Image(
            painter = painterResource(id = R.drawable.sup_logoremovebgpreview),
            contentDescription = null, colorFilter = ColorFilter.tint(
                colorResource(id = R.color.light_purple)
            ),
            modifier = Modifier
                .size(230.dp)
                .align(Alignment.Center)
        )

        // Bottom Branding
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 40.dp),

            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = "From",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {

                Image(
                    painter = painterResource(id = R.drawable.sup_incremovebgpreview),
                    contentDescription = null,
                    modifier = Modifier.size(58.dp),

                    colorFilter = ColorFilter.tint(
                        colorResource(id = R.color.light_purple)
                    )
                )

                Text(
                    text = "Sup Inc",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}