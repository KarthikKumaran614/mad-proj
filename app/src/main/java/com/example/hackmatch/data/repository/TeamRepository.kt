package com.example.hackmatch.data.repository

import com.example.hackmatch.data.dao.TeamDao
import com.example.hackmatch.data.model.Team
import kotlinx.coroutines.flow.Flow

class TeamRepository(private val teamDao: TeamDao) {

    fun getTeamsForUser(userId: Long): Flow<List<Team>> =
        teamDao.getTeamsForUser(userId)

    fun getTeamsForHackathon(hackathonId: Long): Flow<List<Team>> =
        teamDao.getTeamsForHackathon(hackathonId)

    suspend fun getTeamById(teamId: Long): Team? =
        teamDao.getById(teamId)

    suspend fun createTeam(team: Team): Long =
        teamDao.insert(team)

    suspend fun updateTeam(team: Team) =
        teamDao.update(team)
}
