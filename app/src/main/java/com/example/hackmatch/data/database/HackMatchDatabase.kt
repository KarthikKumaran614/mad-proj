package com.example.hackmatch.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.hackmatch.data.dao.*
import com.example.hackmatch.data.model.*
import com.example.hackmatch.data.seed.SeedData
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [User::class, Hackathon::class, Match::class, Message::class, Swipe::class, Team::class],
    version = 1,
    exportSchema = false
)
abstract class HackMatchDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun hackathonDao(): HackathonDao
    abstract fun swipeDao(): SwipeDao
    abstract fun matchDao(): MatchDao
    abstract fun messageDao(): MessageDao
    abstract fun teamDao(): TeamDao

    companion object {
        @Volatile
        private var INSTANCE: HackMatchDatabase? = null

        fun getDatabase(context: Context): HackMatchDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    HackMatchDatabase::class.java,
                    "hackmatch_database"
                )
                    .addCallback(SeedDatabaseCallback())
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }

    private class SeedDatabaseCallback : Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            INSTANCE?.let { database ->
                CoroutineScope(Dispatchers.IO).launch {
                    // Seed users
                    val userDao = database.userDao()
                    SeedData.users.forEach { user ->
                        userDao.insert(user)
                    }
                    // Seed hackathons
                    val hackathonDao = database.hackathonDao()
                    hackathonDao.insertAll(SeedData.hackathons)
                }
            }
        }
    }
}
