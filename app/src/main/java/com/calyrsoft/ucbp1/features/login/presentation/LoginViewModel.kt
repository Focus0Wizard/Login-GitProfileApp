package com.calyrsoft.ucbp1.presentation.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.calyrsoft.ucbp1.features.login.domain.model.User
import com.calyrsoft.ucbp1.features.login.domain.usercase.DoLoginUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LoginViewModel(private val doLoginUseCase: DoLoginUseCase) : ViewModel() {

    private val _user = MutableStateFlow<User?>(null)
    val user: StateFlow<User?> = _user

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun login(email: String, password: String) {
        viewModelScope.launch {
            val result = doLoginUseCase(email, password)
            if (result != null) {
                _user.value = result
            } else {
                _error.value = "Usuario o contraseña incorrectos"
            }
        }
    }
}
