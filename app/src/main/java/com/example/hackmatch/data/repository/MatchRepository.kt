package com.example.hackmatch.data.repository

import com.example.hackmatch.data.dao.MatchDao
import com.example.hackmatch.data.dao.MessageDao
import com.example.hackmatch.data.dao.SwipeDao
import com.example.hackmatch.data.model.Match
import com.example.hackmatch.data.model.Message
import com.example.hackmatch.data.model.Swipe
import kotlinx.coroutines.flow.Flow

class MatchRepository(
    private val swipeDao: SwipeDao,
    private val matchDao: MatchDao,
    private val messageDao: MessageDao
) {
    suspend fun recordSwipe(swipe: Swipe): Long =
        swipeDao.insert(swipe)

    suspend fun getSwipedUserIds(userId: Long): List<Long> =
        swipeDao.getSwipedUserIds(userId)

    suspend fun checkMutualLike(currentUserId: Long, targetId: Long): Swipe? =
        swipeDao.checkMutualLike(currentUserId, targetId)

    suspend fun createMatch(match: Match): Long =
        matchDao.insert(match)

    fun getMatchesForUser(userId: Long): Flow<List<Match>> =
        matchDao.getMatchesForUser(userId)

    suspend fun getMatchById(matchId: Long): Match? =
        matchDao.getById(matchId)

    suspend fun getMatchBetween(user1: Long, user2: Long): Match? =
        matchDao.getMatchBetween(user1, user2)

    // Messages
    fun getMessagesForMatch(matchId: Long): Flow<List<Message>> =
        messageDao.getMessagesForMatch(matchId)

    suspend fun sendMessage(message: Message): Long =
        messageDao.insert(message)

    suspend fun getLastMessage(matchId: Long): Message? =
        messageDao.getLastMessage(matchId)
}
