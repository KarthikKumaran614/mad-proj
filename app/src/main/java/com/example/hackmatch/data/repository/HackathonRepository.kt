package com.example.hackmatch.data.repository

import com.example.hackmatch.data.dao.HackathonDao
import com.example.hackmatch.data.model.Hackathon
import kotlinx.coroutines.flow.Flow

class HackathonRepository(private val hackathonDao: HackathonDao) {

    fun getAllHackathons(): Flow<List<Hackathon>> =
        hackathonDao.getAll()

    suspend fun getHackathonById(id: Long): Hackathon? =
        hackathonDao.getById(id)
}
