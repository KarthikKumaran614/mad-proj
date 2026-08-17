package com.example.hackmatch.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "swipes")
data class Swipe(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val swiperId: Long,
    val swipedId: Long,
    val isLike: Boolean,               // true = right swipe (like), false = left swipe (pass)
    val timestamp: Long = System.currentTimeMillis()
)
