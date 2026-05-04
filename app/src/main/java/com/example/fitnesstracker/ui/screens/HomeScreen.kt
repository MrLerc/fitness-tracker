package com.example.fitnesstracker.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController

@Composable
fun HomeScreen(navController: NavController) {
    Column(
        modifier = Modifier
            .fillMaxSize()
    ) {
        Text(
            text = "Fitness and Nutrition Tracker"
        )

        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column {

                Button(
                    onClick = { navController.navigate("workouts") },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Fitness Tracking")
                }


                Button(
                    onClick = { navController.navigate("weight") },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Weight Tracking")
                }
            }
        }
    }
}