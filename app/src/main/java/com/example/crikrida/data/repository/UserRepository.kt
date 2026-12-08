package com.example.crikrida.data.repository

import com.example.crikrida.data.local.dao.UserDao
import com.example.crikrida.data.local.entity.UserEntity
import com.example.crikrida.security.PasswordHasher

class UserRepository (private val userDao: UserDao) {
    suspend fun insertUser(user: UserEntity) {
        userDao.insert(user)
    }

    suspend fun findByEmail (email: String): UserEntity? {
        return userDao.findByEmail(email)
    }

    suspend fun authenticate(
        email: String,
        password: String
    ): UserEntity? {

        val user = userDao.findByEmail(email)
            ?: return null

        val passwordIsValid =
            PasswordHasher.verify(
                password,
                user.passwordHash
            )

        return if (passwordIsValid) {
            user
        } else {
            null
        }
    }
}