package com.example.hackmatch.data.repository

import com.example.hackmatch.data.dao.UserDao
import com.example.hackmatch.data.model.User
import kotlinx.coroutines.flow.Flow

class UserRepository(private val userDao: UserDao) {

    suspend fun login(email: String, password: String): User? =
        userDao.login(email, password)

    suspend fun register(user: User): Long =
        userDao.insert(user)

    suspend fun getUserById(id: Long): User? =
        userDao.getById(id)

    suspend fun getUserByEmail(email: String): User? =
        userDao.getByEmail(email)

    fun getOtherUsersFromCollege(currentUserId: Long, college: String): Flow<List<User>> =
        userDao.getOtherUsersFromCollege(currentUserId, college)

    suspend fun getUsersByIds(ids: List<Long>): List<User> =
        userDao.getByIds(ids)

    suspend fun updateUser(user: User) =
        userDao.update(user)

    fun getAllUsers(): Flow<List<User>> =
        userDao.getAllUsers()
}
