package com.calyrsoft.ucbp1.features.forgot.data

import com.calyrsoft.ucbp1.features.forgot.domain.repository.ForgotPasswordRepository
import kotlinx.coroutines.delay

class ForgotPasswordRepositoryImpl : ForgotPasswordRepository {
    override suspend fun sendResetLink(email: String): Boolean {
        delay(1000)
        return email.contains("@")
    }
}