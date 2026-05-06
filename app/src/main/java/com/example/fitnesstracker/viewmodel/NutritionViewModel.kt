package com.example.fitnesstracker.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnesstracker.data.FitnessRepository
import com.example.fitnesstracker.data.Meal
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class NutritionViewModel(
    private val repository: FitnessRepository
) : ViewModel() {

    val meals = repository.meals.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        emptyList()
    )

    fun addMeal(name: String, mealType: String, calories: Int) {
        if (name.isBlank() || mealType.isBlank() || calories <= 0) return

        viewModelScope.launch {
            repository.insertMeal(
                Meal(
                    name = name,
                    mealType = mealType,
                    calories = calories
                )
            )
        }
    }

    fun deleteMeal(meal: Meal) {
        viewModelScope.launch {
            repository.deleteMeal(meal)
        }
    }
}