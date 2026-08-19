package com.example.hackmatch.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "hackathons")
data class Hackathon(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val tagline: String = "",
    val description: String = "",
    val date: String = "",             // Display string: "Oct 15-17, 2026"
    val venue: String = "",
    val teamSize: Int = 4,
    val prizes: String = "",           // e.g., "$10,000 Grand Prize"
    val organizer: String = "",
    val imageUrl: String = "",
    val tags: String = "",             // Comma-separated: "AI,Web3,Health"
    val isOnline: Boolean = false,
    val registrationDeadline: String = "",
    val registrationUrl: String = "",
    val accentColor: Long = 0xFF7C4DFF // Purple default
)

fun Hackathon.tagList(): List<String> =
    if (tags.isBlank()) emptyList() else tags.split(",").map { it.trim() }
