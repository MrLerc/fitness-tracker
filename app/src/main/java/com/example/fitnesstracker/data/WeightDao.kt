package com.example.fitnesstracker.data

import androidx.room.*
import com.example.fitnesstracker.data.WeightEntry
import kotlinx.coroutines.flow.Flow

@Dao
interface WeightDao {

    @Query("SELECT * FROM weight_entries ORDER BY id DESC")
    fun getAllWeights(): Flow<List<WeightEntry>>

    @Insert
    suspend fun insertWeight(weightEntry: WeightEntry)

    @Update
    suspend fun updateWeight(weightEntry: WeightEntry)

    @Delete
    suspend fun deleteWeight(weightEntry: WeightEntry)
}