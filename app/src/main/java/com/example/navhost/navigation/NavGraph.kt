package com.example.navhost.navigation


import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

//Imports propios del proyecto
import androidx.compose.runtime.Composable
import androidx.navigation.NavGraph
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.navhost.screens.HomeScreen
import com.example.navhost.screens.LoginScreen
import com.example.navhost.screens.ProfileScreen
import com.example.navhost.screens.SettingScreen

@Composable
fun NavGraph (navController : NavHostController){
    NavHost(navController = navController,
        startDestination = "login"){
        composable("login"){LoginScreen(navController) }
        composable("home"){HomeScreen(navController)}
        composable("profile"){ProfileScreen(navController)}
        composable("settings"){SettingScreen(navController)}
    }
}

