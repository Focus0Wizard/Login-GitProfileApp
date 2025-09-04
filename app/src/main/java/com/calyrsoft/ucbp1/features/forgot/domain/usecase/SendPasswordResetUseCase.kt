package com.calyrsoft.ucbp1.features.forgot.domain.usecase

import com.calyrsoft.ucbp1.features.forgot.domain.repository.ForgotPasswordRepository

class SendPasswordResetUseCase(private val repository: ForgotPasswordRepository) {
    suspend operator fun invoke(email: String): Boolean {
        return repository.sendResetLink(email)
    }
}