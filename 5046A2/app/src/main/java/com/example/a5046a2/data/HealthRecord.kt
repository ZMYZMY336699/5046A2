package com.example.a5046a2.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "health_records")
data class HealthRecord(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val date: String,
    val heartRate: Int,
    val steps: Int,
    val exercise: String
)