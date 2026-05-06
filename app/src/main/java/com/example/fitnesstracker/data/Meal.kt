package com.example.fitnesstracker.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "meals")
data class Meal (
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val mealType: String,
    val calories: Int,
    val date: Long = System.currentTimeMillis()
)