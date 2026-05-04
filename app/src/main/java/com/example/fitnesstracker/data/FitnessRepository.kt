package com.example.fitnesstracker.data

class FitnessRepository(
    private val workoutDao: WorkoutDao,
    private val weightDao: WeightDao
) {
    val workouts = workoutDao.getAllWorkouts()
    val weights = weightDao.getAllWeights()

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
}