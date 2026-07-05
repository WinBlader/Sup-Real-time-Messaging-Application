package com.sup.sup.presentation.communitiesscreen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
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
fun CommunitiesScreen(navController: NavHostController) {

    var isSearching by remember { mutableStateOf(false) }
    var search by remember { mutableStateOf("") }
    var showMenu by remember { mutableStateOf(false) }

    val sampleCommunities = listOf(
        Communities(R.drawable.img, "Tech Enthusiasts", "110 members"),
        Communities(R.drawable.img, "Food Company", "210 members"),
        Communities(R.drawable.img, "Traveller United", "250 members"),
        Communities(R.drawable.img, "Nature Lovers", "354 members")
    )

    Scaffold(

        containerColor = MaterialTheme.colorScheme.background,

        topBar = {

            Box(modifier = Modifier.fillMaxWidth()) {

                Column {

                    Row(
                        modifier = Modifier.padding(top = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {

                        if (isSearching) {

                            TextField(
                                value = search,
                                onValueChange = {
                                    search = it
                                },
                                placeholder = {
                                    Text(
                                        text = "Search",
                                        fontSize = 20.sp,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                },
                                modifier = Modifier.padding(12.dp),
                                singleLine = true,
                                colors = TextFieldDefaults.colors(
                                    focusedContainerColor = Color.Transparent,
                                    unfocusedContainerColor = Color.Transparent,
                                    focusedIndicatorColor = Color.Transparent,
                                    unfocusedIndicatorColor = Color.Transparent,
                                    focusedTextColor = MaterialTheme.colorScheme.onBackground,
                                    unfocusedTextColor = MaterialTheme.colorScheme.onBackground,
                                    cursorColor = MaterialTheme.colorScheme.primary
                                )
                            )

                        } else {

                            Text(
                                text = "Communities",
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.padding(
                                    start = 15.dp,
                                    top = 28.dp
                                )
                            )

                        }

                        Spacer(modifier = Modifier.weight(1f))

                        if (isSearching) {

                            IconButton(
                                onClick = {
                                    isSearching = false
                                    search = ""
                                },
                                modifier = Modifier.padding(bottom = 6.dp)
                            ) {

                                Icon(
                                    painter = painterResource(R.drawable.cross),
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onBackground,
                                    modifier = Modifier.size(15.dp)
                                )

                            }

                        } else {

                            IconButton(
                                onClick = {
                                    isSearching = true
                                },
                                modifier = Modifier.padding(top = 17.dp)
                            ) {

                                Icon(
                                    painter = painterResource(R.drawable.search),
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onBackground,
                                    modifier = Modifier.size(30.dp)
                                )

                            }

                            IconButton(
                                onClick = {
                                    showMenu = true
                                },
                                modifier = Modifier.padding(top = 17.dp)
                            ) {

                                Icon(
                                    painter = painterResource(R.drawable.more),
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onBackground,
                                    modifier = Modifier.size(30.dp)
                                )

                                DropdownMenu(
                                    expanded = showMenu,
                                    onDismissRequest = {
                                        showMenu = false
                                    }
                                ) {

                                    DropdownMenuItem(
                                        text = {
                                            Text(
                                                text = "Settings",
                                                color = MaterialTheme.colorScheme.onSurface
                                            )
                                        },
                                        onClick = {
                                            showMenu = false
                                        }
                                    )

                                }

                            }

                        }

                    }

                    HorizontalDivider(
                        thickness = 2.dp,
                        color = MaterialTheme.colorScheme.outlineVariant
                    )

                }

            }

        },

        bottomBar = {

            BottomNavigationBar(
                navController = navController,
                selectedItem = 2,
                onClick = { index ->

                    when (index) {

                        0 -> navController.navigate(Routes.HomeScreen)

                        1 -> navController.navigate(Routes.UpdateScreen)

                        2 -> navController.navigate(Routes.CommunitiesScreen)

                        3 -> navController.navigate(Routes.CallScreen)

                    }

                }
            )

        }

    ) { innerPadding ->

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {

            Button(
                onClick = {},
                colors = ButtonDefaults.buttonColors(
                    containerColor = colorResource(R.color.light_purple)
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {

                Text(
                    text = "Start a new Community",
                    color = Color.White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )

            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Your Communities",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(
                    horizontal = 16.dp,
                    vertical = 8.dp
                )
            )

            LazyColumn {

                items(sampleCommunities) { community ->

                    CommunityItemDesign(
                        communityItemDesign = community
                    )

                }

            }

        }

    }

}