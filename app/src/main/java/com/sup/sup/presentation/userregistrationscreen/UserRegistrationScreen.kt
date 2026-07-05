package com.sup.sup.presentation.userregistrationscreen

import android.app.Activity
import android.util.Log
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.sup.sup.R
import com.sup.sup.presentation.navigation.Routes
import com.sup.sup.presentation.viewmodels.AuthState
import com.sup.sup.presentation.viewmodels.PhoneAuthViewModel

@Composable
fun UserRegistrationScreen(
    navController: NavController,
    phoneAuthViewModel: PhoneAuthViewModel = hiltViewModel()
) {
    var expanded by remember {
        mutableStateOf(false)
    }
    var selectedcountry by remember {
        mutableStateOf("Select Country")
    }
    var countrycode by remember {
        mutableStateOf("+")
    }
    var phonenumber by remember {
        mutableStateOf("")
    }
    var otp by remember {
        mutableStateOf("")
    }
    var verificationId by remember {
        mutableStateOf<String?>(null)
    }
    val authState by phoneAuthViewModel.authState.collectAsState()
    val context = LocalContext.current
    val activity = LocalContext.current as Activity
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorResource(R.color.white))
            .padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Enter Your Phone Number", modifier = Modifier.padding(top = 12.dp),
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = colorResource(R.color.dark_purple)
        )
        Spacer(modifier = Modifier.height(24.dp))
        Text(
            text = "Sup will need to verify your phone number.",
            color = Color.Black,
            fontSize = 16.sp,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "What's my number?",
            color = colorResource(id = R.color.dark_purple),
            fontSize = 16.sp,
            textAlign = TextAlign.Center
        )
        Spacer(modifier = Modifier.height(16.dp))
        TextButton(onClick = { expanded = true }, modifier = Modifier.fillMaxWidth()) {
            Box(modifier = Modifier.width(230.dp)) {
                Text(
                    text = selectedcountry,
                    modifier = Modifier.align(Alignment.Center),
                    fontSize = 16.sp, color = Color.Black
                )
                Icon(
                    imageVector = Icons.Default.ArrowDropDown,
                    contentDescription = null,

                    modifier = Modifier.align(Alignment.CenterEnd),

                    tint = colorResource(id = R.color.light_purple)
                )
            }

        }
        HorizontalDivider(
            modifier = Modifier.padding(horizontal = 66.dp), thickness = 2.dp,
            color = colorResource(id = R.color.light_purple)
        )
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            modifier = Modifier.fillMaxWidth()
        ) {
            listOf(
                "India",
                "Canada",
                "China",
                "USA",
                "UK",
                "UAE",
                "Saudi Arabia",
                "Singapore",
                "Malaysia",
                "South Korea",
                "Japan",
                "Russia",
                "Australia",
                "New Zealand",
                "South Africa",
                "Brazil",
                "Argentina",
                "Mexico",
                "Peru",
                "Chile",
                "Colombia",
                "Germany",
                "France",
                "Italy",
                "Spain",
                "Netherlands",
                "Belgium",
                "Denmark",
                "Sweden",
                "Norway",
                "Finland"
            ).forEach { country ->
                DropdownMenuItem(text = { Text(text = country) }, onClick = {
                    selectedcountry = country
                    expanded = false
                })
            }
        }
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally
        ) {

            when (authState) {
                is AuthState.Idle, is AuthState.Loading, is AuthState.CodeSent -> {
                    if (authState is AuthState.CodeSent) {
                        verificationId = (authState as AuthState.CodeSent).verificationId
                    }
                    if (verificationId == null) {
                        Spacer(modifier = Modifier.height(16.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            TextField(
                                value = countrycode,
                                onValueChange = { countrycode = it },
                                modifier = Modifier.width(70.dp),
                                singleLine = true,
                                colors = TextFieldDefaults.colors(
                                    focusedContainerColor = Color.Transparent,
                                    unfocusedContainerColor = Color.Transparent,

                                    focusedIndicatorColor = colorResource(R.color.light_purple),
                                    unfocusedIndicatorColor = MaterialTheme.colorScheme.outline,

                                    focusedTextColor = MaterialTheme.colorScheme.onBackground,
                                    unfocusedTextColor = MaterialTheme.colorScheme.onBackground,

                                    cursorColor = colorResource(R.color.light_purple)
                                )
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            TextField(
                                value = phonenumber,
                                onValueChange = { phonenumber = it },
                                placeholder = { Text(text = "Phone Number") },
                                singleLine = true,
                                colors = TextFieldDefaults.colors(
                                    focusedContainerColor = Color.Transparent,
                                    unfocusedContainerColor = Color.Transparent,

                                    focusedIndicatorColor = colorResource(R.color.light_purple),
                                    unfocusedIndicatorColor = MaterialTheme.colorScheme.outline,

                                    focusedTextColor = MaterialTheme.colorScheme.onBackground,
                                    unfocusedTextColor = MaterialTheme.colorScheme.onBackground,

                                    cursorColor = colorResource(R.color.light_purple),

                                    focusedPlaceholderColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                    unfocusedPlaceholderColor = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            )
                        }
                        Spacer(modifier = Modifier.height(16.dp))
                        Button(
                            onClick = {
                                if (phonenumber.isNotEmpty()) {
                                    val fullPhoneNumber = "$countrycode$phonenumber"
                                    phoneAuthViewModel.sendVerificationCode(
                                        fullPhoneNumber,
                                        activity
                                    )
                                } else {
                                    Toast.makeText(
                                        context,
                                        "Please enter a valid phone number",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            },
                            shape = RoundedCornerShape(6.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = colorResource(R.color.dark_purple)

                            )
                        )
                        {
                            Text(
                                text = "Send OTP",
                                color = Color.White
                            )
                        }
                        if (authState is AuthState.Loading) {
                            Spacer(modifier = Modifier.height(16.dp))
                            CircularProgressIndicator()
                        }
                    } else {
                        //OTP Input UI
                        Spacer(modifier = Modifier.height(40.dp))
                        Text(
                            text = "Enter OTP",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            color = colorResource(R.color.dark_purple),
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        TextField(
                            value = otp,
                            onValueChange = { otp = it },
                            placeholder = { Text(text = "OTP") },
                            modifier = Modifier.fillMaxWidth(),
                            singleLine = true,
                            colors = TextFieldDefaults.colors(
                                focusedContainerColor = Color.Transparent,
                                unfocusedContainerColor = Color.Transparent,

                                focusedIndicatorColor = colorResource(R.color.light_purple),
                                unfocusedIndicatorColor = MaterialTheme.colorScheme.outline,

                                focusedTextColor = MaterialTheme.colorScheme.onBackground,
                                unfocusedTextColor = MaterialTheme.colorScheme.onBackground,

                                cursorColor = colorResource(R.color.light_purple),

                                focusedPlaceholderColor = MaterialTheme.colorScheme.onSurfaceVariant,
                                unfocusedPlaceholderColor = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                        )
                        Spacer(modifier = Modifier.height(32.dp))
                        Button(
                            onClick = {
                                if (otp.isNotEmpty() && verificationId != null) {
                                    phoneAuthViewModel.verifyCode(otp, context)
                                } else {
                                    Toast.makeText(
                                        context,
                                        "Please enter a valid OTP",
                                        Toast.LENGTH_SHORT
                                    ).show()

                                }
                            },
                            shape = RoundedCornerShape(6.dp),
                            colors = ButtonDefaults.buttonColors(colorResource(R.color.dark_purple))
                        ) {
                            Text(text = "Verify OTP", color = Color.White)
                        }
                        if (authState is AuthState.Loading) {
                            Spacer(modifier = Modifier.height(16.dp))
                            CircularProgressIndicator()
                        }
                    }

                }

                is AuthState.Success -> {
                    Log.d("PhoneAuth", "LoginSuccessful")
                    phoneAuthViewModel.resetAuthState()
                    navController.navigate(Routes.UserProfileScreen) {
                        popUpTo(Routes.UserRegistrationScreen) {
                            inclusive = true
                        }
                    }

                }

                is AuthState.Error -> {
                    Toast.makeText(
                        context,
                        (authState as AuthState.Error).message,
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }

        }

    }
}


