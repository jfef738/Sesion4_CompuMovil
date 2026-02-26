package com.example.sesion4_compumovil.Navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.example.sesion4_compumovil.Home
import com.example.sesion4_compumovil.SecondScreen
import androidx.navigation.compose.composable

enum class AppScreens{
    Home,
    SecondScreen
}

@Composable
fun navigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = AppScreens.Home.name) {
        composable(route = AppScreens.Home.name) {
            Home(navController)
        }
        composable(route = AppScreens.SecondScreen.name) {
            SecondScreen(navController)

        }
    }
}