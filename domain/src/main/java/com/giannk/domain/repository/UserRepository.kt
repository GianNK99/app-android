package com.giannk.domain.repository

import com.giannk.domain.entity.User

interface UserRepository {
    suspend fun getUser(id: Int): User
    suspend fun login(username: String, password: String): User
}
