package com.calyrsoft.ucbp1.features.login.domain.usercase

import com.calyrsoft.ucbp1.features.login.domain.model.User
import com.calyrsoft.ucbp1.features.login.domain.repository.LoginRepository


class DoLoginUseCase(private val repository: LoginRepository) {
    suspend operator fun invoke(username: String, password: String): User? {
        return repository.login(username, password)
    }
}