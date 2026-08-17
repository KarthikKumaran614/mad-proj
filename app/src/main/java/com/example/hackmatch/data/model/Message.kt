package com.example.hackmatch.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "messages")
data class Message(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val matchId: Long,
    val senderId: Long,
    val content: String,
    val timestamp: Long = System.currentTimeMillis()
)
