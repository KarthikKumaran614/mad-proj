package com.example.hackmatch

import android.app.Application
import android.content.Context
import androidx.datastore.preferences.preferencesDataStore
import com.example.hackmatch.data.database.HackMatchDatabase
import com.example.hackmatch.data.repository.HackathonRepository
import com.example.hackmatch.data.repository.MatchRepository
import com.example.hackmatch.data.repository.TeamRepository
import com.example.hackmatch.data.repository.UserRepository

// DataStore for session management
val Context.dataStore by preferencesDataStore(name = "hackmatch_prefs")

class HackMatchApplication : Application() {

    val database by lazy { HackMatchDatabase.getDatabase(this) }

    val userRepository by lazy { UserRepository(database.userDao()) }
    val hackathonRepository by lazy { HackathonRepository(database.hackathonDao()) }
    val matchRepository by lazy {
        MatchRepository(database.swipeDao(), database.matchDao(), database.messageDao())
    }
    val teamRepository by lazy { TeamRepository(database.teamDao()) }

    companion object {
        lateinit var instance: HackMatchApplication
            private set
    }

    override fun onCreate() {
        super.onCreate()
        instance = this
    }
}
