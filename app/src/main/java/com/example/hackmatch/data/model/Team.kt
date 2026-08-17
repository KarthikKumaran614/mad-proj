package com.example.hackmatch.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "teams")
data class Team(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val hackathonId: Long,
    val name: String,
    val leaderId: Long,
    val memberIds: String = "",        // Comma-separated user IDs
    val createdAt: Long = System.currentTimeMillis()
)

fun Team.memberIdList(): List<Long> =
    if (memberIds.isBlank()) emptyList() else memberIds.split(",").map { it.trim().toLong() }
