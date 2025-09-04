package com.calyrsoft.ucbp1.features.login.domain.repository

import com.calyrsoft.ucbp1.features.login.domain.model.User

interface LoginRepository {
    suspend fun login(username: String, password: String): User?
}