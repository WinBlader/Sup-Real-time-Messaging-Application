package com.sup.sup.presentation.updatescreen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.sup.sup.R
import com.sup.sup.presentation.bottomnavigation.BottomNavigationBar
import com.sup.sup.presentation.navigation.Routes

@Composable
fun UpdateScreen(navController: NavHostController) {

    val scrollState = rememberScrollState()

    val sdata = listOf(
        StatusData(R.drawable.ajay_devgn, "Ajay Devgn", "10 min ago"),
        StatusData(R.drawable.rashmika, "Rashmika Mandanna", "2 min ago"),
        StatusData(R.drawable.sharukhkhan, "Sharukh Khan", "3 min ago"),
        StatusData(R.drawable.akshay_kumar, "Akshay Kumar", "4 min ago")
    )

    val schannel = listOf(
        Channels(
            image = R.drawable.neat_roots,
            name = "Neat Roots",
            description = "Latest news in tech"
        ),
        Channels(
            image = R.drawable.img,
            name = "Food Lover",
            description = "Discover new recipes"
        ),
        Channels(
            image = R.drawable.sup_incremovebgpreview,
            name = "Sup",
            description = "Explore the world"
        )
    )

    Scaffold(

        containerColor = MaterialTheme.colorScheme.background,

        floatingActionButton = {

            FloatingActionButton(
                onClick = {},
                containerColor = colorResource(R.color.light_purple),
                contentColor = Color.White,
                modifier = Modifier.size(65.dp)
            ) {

                Icon(
                    painter = painterResource(R.drawable.baseline_photo_camera_24),
                    contentDescription = null
                )

            }

        },

        bottomBar = {

            BottomNavigationBar(
                navController = navController,
                selectedItem = 1,
                onClick = { index ->

                    when (index) {

                        0 -> navController.navigate(Routes.HomeScreen)

                        1 -> navController.navigate(Routes.UpdateScreen)

                        2 -> navController.navigate(Routes.CommunitiesScreen)

                        3 -> navController.navigate(Routes.CallScreen)

                    }

                }
            )

        },

        topBar = {
            TopBar()
        }

    ) { innerPadding ->

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .verticalScroll(scrollState)
        ) {

            Text(
                text = "Status",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(
                    horizontal = 12.dp,
                    vertical = 8.dp
                )
            )

            MyStatus()

            sdata.forEach {

                StatusItem(statusData = it)

            }

            Spacer(modifier = Modifier.height(16.dp))

            HorizontalDivider(
                color = MaterialTheme.colorScheme.outlineVariant
            )

            Text(
                text = "Channels",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(
                    horizontal = 12.dp,
                    vertical = 8.dp
                )
            )

            Spacer(modifier = Modifier.height(8.dp))

            Column(
                modifier = Modifier.padding(horizontal = 12.dp)
            ) {

                Text(
                    text = "Stay updated on topics that matter to you. Find channels to follow below.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontSize = 14.sp
                )

                Spacer(modifier = Modifier.height(32.dp))

                Text(
                    text = "Find channels to follow",
                    color = MaterialTheme.colorScheme.onBackground,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold
                )

            }

            Spacer(modifier = Modifier.height(16.dp))

            schannel.forEach {

                ChannelItemDesign(channels = it)

            }

        }

    }

}