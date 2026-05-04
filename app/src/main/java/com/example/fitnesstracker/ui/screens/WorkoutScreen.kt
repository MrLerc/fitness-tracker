package com.example.fitnesstracker.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.fitnesstracker.data.Workout
import com.example.fitnesstracker.viewmodel.WorkoutViewModel

@Composable
fun WorkoutScreen(
    navController: NavController,
    viewModel: WorkoutViewModel
) {
    val workouts by viewModel.workouts.collectAsState()

    var workoutName by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("") }
    var duration by remember { mutableStateOf("") }
    var calories by remember { mutableStateOf("") }

    var editingWorkout by remember { mutableStateOf<Workout?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
    ) {
        Text(
            text = "Fitness Tracking",
        )

        OutlinedTextField(
            value = workoutName,
            onValueChange = { workoutName = it },
            label = { Text("Workout name") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = category,
            onValueChange = { category = it },
            label = { Text("Category") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = duration,
            onValueChange = { duration = it },
            label = { Text("Duration in minutes") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = calories,
            onValueChange = { calories = it },
            label = { Text("Calories burned") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                val durationValue = duration.toIntOrNull()
                val caloriesValue = calories.toIntOrNull()

                if (
                    workoutName.isNotBlank() &&
                    category.isNotBlank() &&
                    durationValue != null &&
                    caloriesValue != null
                ) {
                    if (editingWorkout == null) {
                        viewModel.addWorkout(
                            name = workoutName,
                            category = category,
                            durationMinutes = durationValue,
                            caloriesBurned = caloriesValue
                        )
                    } else {
                        viewModel.updateWorkout(
                            editingWorkout!!.copy(
                                name = workoutName,
                                category = category,
                                durationMinutes = durationValue,
                                caloriesBurned = caloriesValue
                            )
                        )

                        editingWorkout = null
                    }

                    workoutName = ""
                    category = ""
                    duration = ""
                    calories = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                if (editingWorkout == null) {
                    "Add Workout"
                } else {
                    "Update Workout"
                }
            )
        }

        Button(
            onClick = { navController.navigate("home") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back to Home")
        }

        LazyColumn {
            items(workouts) { workout ->
                WorkoutCard(
                    workout = workout,
                    onEdit = {
                        editingWorkout = workout
                        workoutName = workout.name
                        category = workout.category
                        duration = workout.durationMinutes.toString()
                        calories = workout.caloriesBurned.toString()
                    },
                    onDelete = {
                        viewModel.deleteWorkout(workout)

                        if (editingWorkout?.id == workout.id) {
                            editingWorkout = null
                            workoutName = ""
                            category = ""
                            duration = ""
                            calories = ""
                        }
                    }
                )
            }
        }
    }
}

@Composable
fun WorkoutCard(
    workout: Workout,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(12.dp)
        ) {
            Text(
                text = workout.name,
            )

            Text("Category: ${workout.category}")
            Text("Duration: ${workout.durationMinutes} minutes")
            Text("Calories burned: ${workout.caloriesBurned}")

            Row {
                Button(onClick = onEdit) {
                    Text("Edit")
                }

                Button(onClick = onDelete) {
                    Text("Delete")
                }
            }
        }
    }
}