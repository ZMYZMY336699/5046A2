package com.example.a5046a2.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface HealthDao {

    @Query("SELECT * FROM health_records ORDER BY id DESC")
    fun getAllRecords(): Flow<List<HealthRecord>>

    @Insert
    suspend fun insert(record: HealthRecord)

    @Delete
    suspend fun delete(record: HealthRecord)

    @Update
    suspend fun update(record: HealthRecord)
}