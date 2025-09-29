package com.C_antuanet.spotifyapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.C_antuanet.spotifyapp.presentation.auth.LoginScreen
import com.C_antuanet.spotifyapp.presentation.auth.LoginScreen
import com.C_antuanet.spotifyapp.presentation.auth.RegisterScreen
import com.C_antuanet.spotifyapp.presentation.home.HomeScreen


@Composable
fun AppNavGraph(){

    val navController = rememberNavController()

    NavHost(navController = navController,
        startDestination = "home"){

        composable("register") { RegisterScreen(navController) }
        composable ("login") { LoginScreen(navController) }
        composable ("home") { HomeScreen() }
    }
}
