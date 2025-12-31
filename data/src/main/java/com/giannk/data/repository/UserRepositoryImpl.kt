package com.giannk.data.repository

import com.giannk.data.local.AppDatabase
import com.giannk.data.local.UserEntity
import com.giannk.data.network.ApiService
import com.giannk.data.network.LoginRequest
import com.giannk.domain.entity.User
import com.giannk.domain.repository.UserRepository
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(
    private val api: ApiService,
    private val db: AppDatabase
) : UserRepository {

    override suspend fun getUser(id: Int): User {
        val local = db.userDao().getById(id)
        if (local != null) return local.toDomain()
        val dto = api.getUser(id)
        val entity = dto.toEntity()
        db.userDao().insert(entity)
        return entity.toDomain()
    }

    override suspend fun login(username: String, password: String): User {
        val resp = api.login(LoginRequest(username, password))
        val entity = UserEntity(resp.id, resp.name, resp.email)
        db.userDao().insert(entity)
        return entity.toDomain()
    }
}

// Mappers
fun UserEntity.toDomain() = User(id = id, name = name, email = email)
fun com.giannk.data.network.UserDto.toEntity() = UserEntity(id = id, name = name, email = email)
