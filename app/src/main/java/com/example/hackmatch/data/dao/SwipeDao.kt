package com.example.hackmatch.data.dao

import androidx.room.*
import com.example.hackmatch.data.model.Swipe
import com.example.hackmatch.data.model.Match
import kotlinx.coroutines.flow.Flow

@Dao
interface SwipeDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(swipe: Swipe): Long

    @Query("SELECT * FROM swipes WHERE swiperId = :userId AND swipedId = :targetId LIMIT 1")
    suspend fun getSwipe(userId: Long, targetId: Long): Swipe?

    @Query("SELECT swipedId FROM swipes WHERE swiperId = :userId")
    suspend fun getSwipedUserIds(userId: Long): List<Long>

    // Check if target already liked the current user (for mutual match detection)
    @Query("SELECT * FROM swipes WHERE swiperId = :targetId AND swipedId = :currentUserId AND isLike = 1 LIMIT 1")
    suspend fun checkMutualLike(currentUserId: Long, targetId: Long): Swipe?
}

@Dao
interface MatchDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(match: Match): Long

    @Query("SELECT * FROM matches WHERE userId1 = :userId OR userId2 = :userId")
    fun getMatchesForUser(userId: Long): Flow<List<Match>>

    @Query("SELECT * FROM matches WHERE id = :matchId")
    suspend fun getById(matchId: Long): Match?

    @Query("""
        SELECT * FROM matches 
        WHERE (userId1 = :user1 AND userId2 = :user2) 
           OR (userId1 = :user2 AND userId2 = :user1) 
        LIMIT 1
    """)
    suspend fun getMatchBetween(user1: Long, user2: Long): Match?
}
