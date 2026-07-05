package com.sup.sup.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.sup.sup.presentation.callscreen.CallScreen
import com.sup.sup.presentation.communitiesscreen.CommunitiesScreen
import com.sup.sup.presentation.homescreen.HomeScreen
import com.sup.sup.presentation.profilescreen.UserProfileScreen
import com.sup.sup.presentation.splashscreen.SplashScreen
import com.sup.sup.presentation.updatescreen.UpdateScreen
import com.sup.sup.presentation.userregistrationscreen.UserRegistrationScreen
import com.sup.sup.presentation.welcomescreen.WelcomeScreen

@Composable
fun SupNavigationSystem() {
    val navController = rememberNavController()
    NavHost(startDestination = Routes.SplashScreen, navController = navController) {
        composable<Routes.SplashScreen> {
            SplashScreen(navController)
        }
        composable<Routes.WelcomeScreen> {
            WelcomeScreen(navController)
        }
        composable<Routes.UserRegistrationScreen> {
            UserRegistrationScreen(navController)
        }
        composable<Routes.HomeScreen> {
            HomeScreen(navController, homeBaseViewModel = hiltViewModel())
        }
        composable<Routes.UpdateScreen> {
            UpdateScreen(navController)
        }
        composable<Routes.CommunitiesScreen> {
            CommunitiesScreen(navController)
        }
        composable<Routes.CallScreen> {
            CallScreen(navController)
        }
        composable<Routes.UserProfileScreen> {
            UserProfileScreen(
                phoneAuthViewModel = hiltViewModel(),
                navHostController = navController
            )
        }
    }
}