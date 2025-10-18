package com.example.practica1moviles22101735.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.practica1moviles22101735.presentation.home.HomeScreen
import com.example.practica1moviles22101735.presentation.water.WaterScreen
import com.example.practica1moviles22101735.presentation.activity.ActivityScreen
import com.example.practica1moviles22101735.presentation.cars.CarsScreen

@Composable
fun AppNavigation() {
    val navController: NavHostController = rememberNavController()
    NavHost(navController = navController, startDestination = "home") {
        composable("home") { HomeScreen(navController) }
        composable("water") { WaterScreen(navController) }
        composable("activity") { ActivityScreen(navController) }
        composable("cars") { CarsScreen(navController) }
    }
}