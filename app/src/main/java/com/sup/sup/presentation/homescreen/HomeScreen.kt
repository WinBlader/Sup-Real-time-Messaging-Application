package com.sup.sup.presentation.homescreen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.google.firebase.auth.FirebaseAuth
import com.sup.sup.R
import com.sup.sup.presentation.bottomnavigation.BottomNavigationBar
import com.sup.sup.presentation.chatbox.ChatDesign
import com.sup.sup.presentation.chatbox.ChatDesignModel
import com.sup.sup.presentation.navigation.Routes
import com.sup.sup.presentation.thememanager.ThemeManager
import com.sup.sup.presentation.viewmodels.BaseViewModel

@Composable
fun HomeScreen(
    navController: NavHostController,
    homeBaseViewModel: BaseViewModel
) {

    var showPopUp by remember {
        mutableStateOf(false)
    }

    var showMenu by remember {
        mutableStateOf(false)
    }

    var isSearching by remember {
        mutableStateOf(false)
    }

    var searchText by remember {
        mutableStateOf("")
    }

    val chatData by homeBaseViewModel.chatList.collectAsState()

    val userId = FirebaseAuth.getInstance().currentUser?.uid

    val isDarkTheme by ThemeManager.isDarkTheme

    LaunchedEffect(userId) {

        if (userId != null) {

            homeBaseViewModel.getChatForUser(userId) { }

        }

    }

    Scaffold(

        containerColor = MaterialTheme.colorScheme.background,

        floatingActionButton = {

            FloatingActionButton(

                onClick = {

                    showPopUp = true

                },

                containerColor = colorResource(R.color.light_purple),
                contentColor = Color.White,
                modifier = Modifier.size(65.dp)

            ) {

                Icon(

                    painter = painterResource(R.drawable.add_chat_icon),

                    contentDescription = null,

                    modifier = Modifier.size(28.dp),

                    tint = MaterialTheme.colorScheme.onPrimary

                )

            }

        },

        bottomBar = {

            BottomNavigationBar(

                navController,

                selectedItem = 0,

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
                .fillMaxSize()
                .padding(innerPadding)
                .background(MaterialTheme.colorScheme.background)

        ) {

            // ---------------- TOP BAR ----------------

            Box(

                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 8.dp)

            ) {

                if (isSearching) {

                    TextField(

                        value = searchText,

                        onValueChange = {

                            searchText = it

                        },

                        placeholder = {

                            Text("Search")

                        },

                        modifier = Modifier
                            .fillMaxWidth(0.78f)
                            .align(Alignment.CenterStart),

                        singleLine = true,

                        colors = TextFieldDefaults.colors(

                            focusedContainerColor =
                                MaterialTheme.colorScheme.surface,

                            unfocusedContainerColor =
                                MaterialTheme.colorScheme.surface,

                            focusedIndicatorColor = Color.Transparent,

                            unfocusedIndicatorColor = Color.Transparent,

                            focusedTextColor =
                                MaterialTheme.colorScheme.onSurface,

                            unfocusedTextColor =
                                MaterialTheme.colorScheme.onSurface,

                            cursorColor =
                                MaterialTheme.colorScheme.primary

                        )

                    )

                } else {
                    Text(

                        text = "Sup",

                        fontSize = 28.sp,

                        fontStyle = FontStyle.Normal,

                        fontWeight = FontWeight.Bold,

                        color = if (isDarkTheme)
                            colorResource(R.color.light_purple)
                        else
                            colorResource(R.color.dark_purple),

                        modifier = Modifier.align(Alignment.CenterStart),

                        fontFamily = FontFamily.SansSerif

                    )

                    Row(

                        modifier = Modifier.align(Alignment.CenterEnd),

                        verticalAlignment = Alignment.CenterVertically

                    ) {

                        IconButton(
                            onClick = {
                                // Camera
                            }
                        ) {

                            Icon(

                                painter = painterResource(R.drawable.camera),

                                contentDescription = "Camera",

                                modifier = Modifier.size(24.dp),

                                tint = MaterialTheme.colorScheme.onBackground

                            )

                        }

                        IconButton(

                            onClick = {

                                if (isSearching) {

                                    isSearching = false
                                    searchText = ""

                                } else {

                                    isSearching = true

                                }

                            }

                        ) {

                            Icon(

                                painter = painterResource(

                                    if (isSearching)
                                        R.drawable.cross
                                    else
                                        R.drawable.search

                                ),

                                contentDescription = "Search",

                                modifier = Modifier.size(24.dp),

                                tint = MaterialTheme.colorScheme.onBackground

                            )

                        }

                        Box {

                            IconButton(

                                onClick = {

                                    showMenu = true

                                }

                            ) {

                                Icon(

                                    painter = painterResource(R.drawable.more),

                                    contentDescription = "More",

                                    modifier = Modifier.size(24.dp),

                                    tint = MaterialTheme.colorScheme.onBackground

                                )

                            }

                            DropdownMenu(

                                expanded = showMenu,

                                onDismissRequest = {

                                    showMenu = false

                                },

                                containerColor =
                                    MaterialTheme.colorScheme.surface

                            ) {

                                DropdownMenuItem(

                                    text = {

                                        Text("New Group")

                                    },

                                    onClick = {

                                        showMenu = false

                                    }

                                )

                                DropdownMenuItem(

                                    text = {

                                        Text("New Broadcast")

                                    },

                                    onClick = {

                                        showMenu = false

                                    }

                                )

                                DropdownMenuItem(

                                    text = {

                                        Text("Linked Devices")

                                    },

                                    onClick = {

                                        showMenu = false

                                    }

                                )

                                DropdownMenuItem(

                                    text = {

                                        Text("Starred Messages")

                                    },

                                    onClick = {

                                        showMenu = false

                                    }

                                )

                                HorizontalDivider()

                                DropdownMenuItem(

                                    text = {

                                        Row(

                                            verticalAlignment =
                                                Alignment.CenterVertically,

                                            modifier = Modifier.fillMaxWidth()

                                        ) {

                                            Text(

                                                text = "Dark Mode",

                                                modifier = Modifier.weight(1f)

                                            )

                                            Switch(

                                                checked = isDarkTheme,

                                                onCheckedChange = {

                                                    ThemeManager.isDarkTheme.value =
                                                        it

                                                }

                                            )

                                        }

                                    },

                                    onClick = {}

                                )

                                HorizontalDivider()

                                DropdownMenuItem(

                                    text = {

                                        Text("Settings")

                                    },

                                    onClick = {

                                        showMenu = false

                                        navController.navigate(
                                            Routes.SettingsScreen
                                        )

                                    }

                                )

                            }

                        }

                    }

                }

            }

            HorizontalDivider(
                color = MaterialTheme.colorScheme.outlineVariant
            )
            // ---------- Popup ----------

            if (showPopUp) {

                AddUserPopup(

                    onDismiss = {

                        showPopUp = false

                    },

                    onUserAdded = { user ->

                        homeBaseViewModel.addChat(user)

                        showPopUp = false

                    },

                    baseViewModel = homeBaseViewModel

                )

            }

            // ---------- Chat List ----------

            LazyColumn(

                modifier = Modifier.weight(1f),

                contentPadding = PaddingValues(vertical = 4.dp)

            ) {

                items(chatData) { chat ->

                    ChatDesign(

                        chatListModel = chat,

                        onClick = {

                            navController.navigate(

                                Routes.ChatScreen.createRoutes(

                                    chat.phoneNumber ?: ""

                                )

                            )

                        },

                        baseViewModel = homeBaseViewModel

                    )

                }

            }

        }

    }

}

@Composable
fun AddUserPopup(
    onDismiss: () -> Unit,
    onUserAdded: (ChatDesignModel) -> Unit,
    baseViewModel: BaseViewModel
) {

    var phoneNumber by remember {
        mutableStateOf("")
    }

    var isSearching by remember {
        mutableStateOf(false)
    }

    var foundUser by remember {
        mutableStateOf<ChatDesignModel?>(null)
    }

    Card(

        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),

        shape = RoundedCornerShape(16.dp),

        colors = CardDefaults.cardColors(

            containerColor = MaterialTheme.colorScheme.surface

        )

    ) {

        Column(

            modifier = Modifier.padding(16.dp)

        ) {

            Text(

                text = "Add New Chat",

                style = MaterialTheme.typography.titleLarge,

                color = MaterialTheme.colorScheme.onSurface

            )

            Spacer(modifier = Modifier.height(16.dp))

            TextField(

                value = phoneNumber,

                onValueChange = {

                    phoneNumber = it

                },

                placeholder = {

                    Text("Enter phone number")

                },

                singleLine = true,

                modifier = Modifier.fillMaxWidth(),

                colors = TextFieldDefaults.colors(

                    focusedContainerColor =
                        MaterialTheme.colorScheme.surfaceVariant,

                    unfocusedContainerColor =
                        MaterialTheme.colorScheme.surfaceVariant,

                    focusedIndicatorColor = Color.Transparent,

                    unfocusedIndicatorColor = Color.Transparent,

                    focusedTextColor =
                        MaterialTheme.colorScheme.onSurface,

                    unfocusedTextColor =
                        MaterialTheme.colorScheme.onSurface,

                    cursorColor =
                        MaterialTheme.colorScheme.primary

                )

            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(

                modifier = Modifier.fillMaxWidth(),

                horizontalArrangement = Arrangement.End

            ) {

                OutlinedButton(

                    onClick = onDismiss

                ) {

                    Text("Cancel")

                }

                Spacer(modifier = Modifier.width(8.dp))

                Button(

                    onClick = {

                        isSearching = true

                        baseViewModel.searchUserByPhoneNumber(
                            phoneNumber
                        ) { user ->

                            isSearching = false

                            foundUser = user

                        }

                    },

                    colors = ButtonDefaults.buttonColors(

                        containerColor =
                            colorResource(R.color.light_purple)

                    )

                ) {

                    Text("Search")

                }

            }

            if (isSearching) {

                Spacer(modifier = Modifier.height(20.dp))

                CircularProgressIndicator(

                    color = MaterialTheme.colorScheme.primary

                )

            }

            foundUser?.let { user ->

                Spacer(modifier = Modifier.height(20.dp))

                Text(

                    text = "Name : ${user.name}",

                    color = MaterialTheme.colorScheme.onSurface

                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(

                    text = "Phone : ${user.phoneNumber}",

                    color = MaterialTheme.colorScheme.onSurface

                )

                Spacer(modifier = Modifier.height(20.dp))

                Button(

                    onClick = {

                        onUserAdded(user)

                        onDismiss()

                    },

                    modifier = Modifier.fillMaxWidth(),

                    colors = ButtonDefaults.buttonColors(

                        containerColor =
                            colorResource(R.color.light_purple)

                    )

                ) {

                    Text("Add Chat")

                }

            }

        }

    }

}