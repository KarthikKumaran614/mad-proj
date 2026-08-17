package com.example.hackmatch.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "matches")
data class Match(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val userId1: Long,
    val userId2: Long,
    val timestamp: Long = System.currentTimeMillis(),
    val status: String = "MATCHED"     // PENDING, MATCHED
)
