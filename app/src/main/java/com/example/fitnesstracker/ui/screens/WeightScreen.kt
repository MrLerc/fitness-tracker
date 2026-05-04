package com.example.fitnesstracker.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.example.fitnesstracker.data.WeightEntry
import com.example.fitnesstracker.viewmodel.WeightViewModel

@Composable
fun WeightScreen(
    navController: NavController,
    viewModel: WeightViewModel
) {
    val weights by viewModel.weights.collectAsState()

    var weight by remember { mutableStateOf("") }
    var height by remember { mutableStateOf("") }

    var editingWeightEntry by remember { mutableStateOf<WeightEntry?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
    ) {
        Text(
            text = "Weight Tracking",
        )

        OutlinedTextField(
            value = weight,
            onValueChange = { weight = it },
            label = { Text("Weight in kg") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = height,
            onValueChange = { height = it },
            label = { Text("Height in cm") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                val weightValue = weight.toDoubleOrNull()
                val heightValue = height.toDoubleOrNull()

                if (
                    weightValue != null &&
                    heightValue != null &&
                    weightValue > 0 &&
                    heightValue > 0
                ) {
                    if (editingWeightEntry == null) {
                        viewModel.addWeight(
                            weightKg = weightValue,
                            heightCm = heightValue
                        )
                    } else {
                        viewModel.updateWeight(
                            editingWeightEntry!!.copy(
                                weightKg = weightValue,
                                heightCm = heightValue
                            )
                        )

                        editingWeightEntry = null
                    }

                    weight = ""
                    height = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                if (editingWeightEntry == null) {
                    "Add Measurement"
                } else {
                    "Update Measurement"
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
            items(weights) { entry ->
                val bmi = viewModel.calculateBmi(
                    weightKg = entry.weightKg,
                    heightCm = entry.heightCm
                )

                WeightCard(
                    entry = entry,
                    bmi = bmi,
                    onEdit = {
                        editingWeightEntry = entry
                        weight = entry.weightKg.toString()
                        height = entry.heightCm.toString()
                    },
                    onDelete = {
                        viewModel.deleteWeight(entry)

                        if (editingWeightEntry?.id == entry.id) {
                            editingWeightEntry = null
                            weight = ""
                            height = ""
                        }
                    }
                )
            }
        }
    }
}

@Composable
fun WeightCard(
    entry: WeightEntry,
    bmi: Double,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
    ) {
        Column(
        ) {
            Text(
                text = "Weight Entry",
            )

            Text("Weight: ${entry.weightKg} kg")
            Text("Height: ${entry.heightCm} cm")
            Text("BMI: %.2f".format(bmi))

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