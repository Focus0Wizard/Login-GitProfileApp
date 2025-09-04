package com.calyrsoft.ucbp1.features.login.data.repository

import com.calyrsoft.ucbp1.features.login.domain.model.User
import com.calyrsoft.ucbp1.features.login.domain.repository.LoginRepository

class LoginRepositoryImpl : LoginRepository {
    override suspend fun login(username: String, password: String): User? {
        return if (username == "ion" && password == "1234") {
            User("Jhonn", "Hamilton")
        } else null
    }
}