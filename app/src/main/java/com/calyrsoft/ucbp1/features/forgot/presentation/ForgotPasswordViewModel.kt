package com.calyrsoft.ucbp1.features.forgot.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.calyrsoft.ucbp1.features.forgot.domain.usecase.SendPasswordResetUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ForgotPasswordViewModel(
    private val sendPasswordResetUseCase: SendPasswordResetUseCase
) : ViewModel() {

    private val _success = MutableStateFlow<Boolean?>(null)
    val success: StateFlow<Boolean?> = _success

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun sendResetLink(email: String) {
        viewModelScope.launch {
            val result = sendPasswordResetUseCase(email)
            if (result) {
                _success.value = true
                _error.value = null
            } else {
                _success.value = false
                _error.value = "Correo no válido"
            }
        }
    }
}