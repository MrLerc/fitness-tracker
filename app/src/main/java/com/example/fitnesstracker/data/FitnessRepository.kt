package com.example.fitnesstracker.data

import com.example.fitnesstracker.data.WeightEntry
import com.example.fitnesstracker.data.Workout

class FitnessRepository(
    private val workoutDao: WorkoutDao,
    private val weightDao: WeightDao,
    private val mealDao: MealDao
) {
    val workouts = workoutDao.getAllWorkouts()
    val weights = weightDao.getAllWeights()

    val meals = mealDao.getAllMeals()

    suspend fun insertWorkout(workout: Workout) {
        workoutDao.insertWorkout(workout)
    }

    suspend fun updateWorkout(workout: Workout) {
        workoutDao.updateWorkout(workout)
    }

    suspend fun deleteWorkout(workout: Workout) {
        workoutDao.deleteWorkout(workout)
    }

    suspend fun insertWeight(weightEntry: WeightEntry) {
        weightDao.insertWeight(weightEntry)
    }

    suspend fun updateWeight(weightEntry: WeightEntry) {
        weightDao.updateWeight(weightEntry)
    }

    suspend fun deleteWeight(weightEntry: WeightEntry) {
        weightDao.deleteWeight(weightEntry)
    }

    suspend fun insertMeal(meal: Meal) {
        mealDao.insertMeal(meal)
    }

    suspend fun deleteMeal(meal: Meal) {
        mealDao.deleteMeal(meal)
    }
}