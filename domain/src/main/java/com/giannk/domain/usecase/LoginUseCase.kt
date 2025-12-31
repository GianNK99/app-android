package com.giannk.domain.usecase

import com.giannk.domain.entity.User
import com.giannk.domain.repository.UserRepository
import javax.inject.Inject

class LoginUseCase @Inject constructor(private val repo: UserRepository) {
    suspend operator fun invoke(username: String, password: String): User =
        repo.login(username, password)
}
