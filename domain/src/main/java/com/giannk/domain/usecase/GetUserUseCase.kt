package com.giannk.domain.usecase

import com.giannk.domain.entity.User
import com.giannk.domain.repository.UserRepository
import javax.inject.Inject

class GetUserUseCase @Inject constructor(private val repo: UserRepository) {
    suspend operator fun invoke(id: Int): User = repo.getUser(id)
}
