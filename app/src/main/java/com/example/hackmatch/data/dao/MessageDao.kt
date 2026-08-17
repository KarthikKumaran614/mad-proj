package com.example.hackmatch.data.dao

import androidx.room.*
import com.example.hackmatch.data.model.Message
import kotlinx.coroutines.flow.Flow

@Dao
interface MessageDao {
    @Query("SELECT * FROM messages WHERE matchId = :matchId ORDER BY timestamp ASC")
    fun getMessagesForMatch(matchId: Long): Flow<List<Message>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(message: Message): Long

    @Query("SELECT * FROM messages WHERE matchId = :matchId ORDER BY timestamp DESC LIMIT 1")
    suspend fun getLastMessage(matchId: Long): Message?
}
