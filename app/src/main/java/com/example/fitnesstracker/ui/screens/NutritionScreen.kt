package com.example.fitnesstracker.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.fitnesstracker.data.Meal
import com.example.fitnesstracker.viewmodel.NutritionViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NutritionScreen(
    navController: NavController,
    viewModel: NutritionViewModel
) {
    val meals by viewModel.meals.collectAsState()

    var mealName by remember { mutableStateOf("") }
    var mealType by remember { mutableStateOf("") }
    var calories by remember { mutableStateOf("") }

    var expanded by remember { mutableStateOf(false) }

    val mealTypes = listOf(
        "Breakfast",
        "Lunch",
        "Dinner",
        "Snack"
    )

    val groupedMeals = meals.groupBy {
        formatDate(it.date)
    }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        Text("Nutrition Tracking")

        OutlinedTextField(
            value = mealName,
            onValueChange = { mealName = it },
            label = { Text("Meal name") },
            modifier = Modifier.fillMaxWidth()
        )

        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = {
                expanded = !expanded
            }
        ) {
            OutlinedTextField(
                value = mealType,
                onValueChange = {},
                readOnly = true,
                label = { Text("Meal Type") },
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(
                        expanded = expanded
                    )
                },
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
            )

            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = {
                    expanded = false
                }
            ) {
                mealTypes.forEach { type ->
                    DropdownMenuItem(
                        text = {
                            Text(type)
                        },
                        onClick = {
                            mealType = type
                            expanded = false
                        }
                    )
                }
            }
        }

        OutlinedTextField(
            value = calories,
            onValueChange = { calories = it },
            label = { Text("Calories") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                val caloriesValue = calories.toIntOrNull()

                if (
                    mealName.isNotBlank() &&
                    mealType.isNotBlank() &&
                    caloriesValue != null
                ) {
                    viewModel.addMeal(
                        name = mealName,
                        mealType = mealType,
                        calories = caloriesValue
                    )

                    mealName = ""
                    mealType = ""
                    calories = ""
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Add Meal")
        }

        Button(
            onClick = {
                navController.navigate("home")
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back to Home")
        }

        LazyColumn {
            groupedMeals.forEach { (date, mealsForDate) ->

                item {
                    Text(
                        text = date,
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.padding(8.dp)
                    )

                    Text(
                        text = "Total Calories: ${mealsForDate.sumOf { it.calories }}",
                        modifier = Modifier.padding(start = 8.dp, bottom = 8.dp)
                    )
                }

                items(mealsForDate) { meal ->
                    MealCard(
                        meal = meal,
                        onDelete = {
                            viewModel.deleteMeal(meal)
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun MealCard(
    meal: Meal,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(12.dp)
        ) {
            Text(text = meal.name)

            Text("Type: ${meal.mealType}")

            Text("Calories: ${meal.calories}")

            Button(
                onClick = onDelete
            ) {
                Text("Delete")
            }
        }
    }
}

fun formatDate(date: Long): String {
    val formatter = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
    return formatter.format(Date(date))
}