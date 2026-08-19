package com.example.hackmatch.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class User(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val email: String,
    val password: String,
    val college: String = "MIT",
    val year: String = "1st",       // 1st, 2nd, 3rd, 4th
    val bio: String = "",
    val skills: String = "",           // Comma-separated: "Kotlin,Python,React"
    val profileImageUrl: String = "",
    val github: String = "",
    val linkedin: String = "",
    val leetcodeId: String = "",
    val lookingFor: String = "",       // What they seek in teammates
    val avatarColor: Int = 0           // For generated avatar background color
)

// Extension to get skills as a list
fun User.skillList(): List<String> =
    if (skills.isBlank()) emptyList() else skills.split(",").map { it.trim() }
