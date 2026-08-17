package com.example.hackmatch.data.dao

import androidx.room.*
import com.example.hackmatch.data.model.Hackathon
import kotlinx.coroutines.flow.Flow

@Dao
interface HackathonDao {
    @Query("SELECT * FROM hackathons")
    fun getAll(): Flow<List<Hackathon>>

    @Query("SELECT * FROM hackathons WHERE id = :id")
    suspend fun getById(id: Long): Hackathon?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(hackathon: Hackathon): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(hackathons: List<Hackathon>)

    @Delete
    suspend fun delete(hackathon: Hackathon)
}
