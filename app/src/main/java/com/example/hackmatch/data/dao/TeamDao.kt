package com.example.hackmatch.data.dao

import androidx.room.*
import com.example.hackmatch.data.model.Team
import kotlinx.coroutines.flow.Flow

@Dao
interface TeamDao {
    @Query("SELECT * FROM teams WHERE hackathonId = :hackathonId")
    fun getTeamsForHackathon(hackathonId: Long): Flow<List<Team>>

    @Query("SELECT * FROM teams WHERE id = :teamId")
    suspend fun getById(teamId: Long): Team?

    @Query("SELECT * FROM teams WHERE leaderId = :userId OR memberIds LIKE '%' || :userId || '%'")
    fun getTeamsForUser(userId: Long): Flow<List<Team>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(team: Team): Long

    @Update
    suspend fun update(team: Team)

    @Delete
    suspend fun delete(team: Team)
}
