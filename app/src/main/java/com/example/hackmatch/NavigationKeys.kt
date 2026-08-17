package com.example.hackmatch

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

// Auth flow
@Serializable data object Splash : NavKey
@Serializable data object Login : NavKey
@Serializable data object Register : NavKey
@Serializable data object ProfileSetup : NavKey

// Main flow (bottom nav)
@Serializable data object Main : NavKey
@Serializable data object Discover : NavKey
@Serializable data object Matches : NavKey
@Serializable data object Hackathons : NavKey
@Serializable data object MyTeams : NavKey
@Serializable data object MyProfile : NavKey

// Detail screens
@Serializable data class Chat(val matchId: Long, val userId: Long) : NavKey
@Serializable data class HackathonDetail(val hackathonId: Long) : NavKey
