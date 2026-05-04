package com.example.fitnesstracker.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnesstracker.data.FitnessRepository
import com.example.fitnesstracker.data.Workout
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class WorkoutViewModel(
    private val repository: FitnessRepository
) : ViewModel() {

    val workouts = repository.workouts.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        emptyList()
    )

    fun addWorkout(
        name: String,
        category: String,
        durationMinutes: Int,
        caloriesBurned: Int
    ) {
        viewModelScope.launch {
            repository.insertWorkout(
                Workout(
                    name = name,
                    category = category,
                    durationMinutes = durationMinutes,
                    caloriesBurned = caloriesBurned
                )
            )
        }
    }

    fun updateWorkout(workout: Workout) {
        viewModelScope.launch {
            repository.updateWorkout(workout)
        }
    }

    fun deleteWorkout(workout: Workout) {
        viewModelScope.launch {
            repository.deleteWorkout(workout)
        }
    }
}