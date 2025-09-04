package com.calyrsoft.ucbp1.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.calyrsoft.ucbp1.features.forgot.presentation.ForgotPasswordScreen
import com.calyrsoft.ucbp1.features.github.presentation.GithubScreen
import com.calyrsoft.ucbp1.presentation.login.LoginScreen


@Composable
fun AppNavigation() {
    val navController: NavHostController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.LoginScreen.route
    ) {
        composable(Screen.Github.route) {
            GithubScreen(modifier = Modifier)
        }
        composable(Screen.LoginScreen.route){
            LoginScreen(
                onSuccess = {
                        navController.navigate(Screen.ForgotPasswordScreen.route)
                }
            )
        }
        composable(Screen.Home.route) {

        }
        composable(Screen.Profile.route) {

        }
        composable(Screen.ForgotPasswordScreen.route){
            ForgotPasswordScreen(
                onBackClick = {
                        navController.navigate(Screen.LoginScreen.route)
                }
            )
        }
    }
}