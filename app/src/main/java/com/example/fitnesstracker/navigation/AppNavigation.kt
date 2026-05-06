package com.example.fitnesstracker.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.fitnesstracker.data.FitnessRepository
import com.example.fitnesstracker.ui.screens.HomeScreen
import com.example.fitnesstracker.ui.screens.NutritionScreen
import com.example.fitnesstracker.ui.screens.WeightScreen
import com.example.fitnesstracker.ui.screens.WorkoutScreen
import com.example.fitnesstracker.viewmodel.NutritionViewModel
import com.example.fitnesstracker.viewmodel.WeightViewModel
import com.example.fitnesstracker.viewmodel.WorkoutViewModel

@Composable
fun AppNavigation(repository: FitnessRepository) {
    val navController = rememberNavController()

    val workoutViewModel = remember {
        WorkoutViewModel(repository)
    }

    val weightViewModel = remember {
        WeightViewModel(repository)
    }

    val nutritionViewModel = remember {
        NutritionViewModel(repository)
    }

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") {
            HomeScreen(navController)
        }

        composable("workouts") {
            WorkoutScreen(navController, workoutViewModel)
        }

        composable("weight") {
            WeightScreen(navController, weightViewModel)
        }

        composable("nutrition"){
            NutritionScreen(navController, nutritionViewModel)
        }
    }
}