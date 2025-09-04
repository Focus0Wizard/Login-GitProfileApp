package com.calyrsoft.ucbp1.features.forgot.domain.repository

interface ForgotPasswordRepository {
    suspend fun sendResetLink(email: String): Boolean
}