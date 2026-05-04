package com.example.fitnesstracker.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitnesstracker.data.FitnessRepository
import com.example.fitnesstracker.data.WeightEntry
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class WeightViewModel(
    private val repository: FitnessRepository
) : ViewModel() {

    val weights = repository.weights.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        emptyList()
    )

    fun addWeight(weightKg: Double, heightCm: Double) {
        viewModelScope.launch {
            repository.insertWeight(
                WeightEntry(
                    weightKg = weightKg,
                    heightCm = heightCm
                )
            )
        }
    }

    fun updateWeight(weightEntry: WeightEntry) {
        viewModelScope.launch {
            repository.updateWeight(weightEntry)
        }
    }

    fun deleteWeight(weightEntry: WeightEntry) {
        viewModelScope.launch {
            repository.deleteWeight(weightEntry)
        }
    }

    fun calculateBmi(weightKg: Double, heightCm: Double): Double {
        val heightMeters = heightCm / 100
        return weightKg / (heightMeters * heightMeters)
    }
}