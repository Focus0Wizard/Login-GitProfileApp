package com.calyrsoft.ucbp1.presentation.login

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.calyrsoft.ucbp1.R
import com.calyrsoft.ucbp1.navigation.Screen
import com.calyrsoft.ucbp1.features.github.presentation.GithubScreen
import org.koin.androidx.compose.koinViewModel


@Composable
fun LoginScreen(viewModel: LoginViewModel = koinViewModel (),
                onSuccess: () -> Unit) {
    val user by viewModel.user.collectAsState()
    val error by viewModel.error.collectAsState()

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        TextField(value = email, onValueChange = { email = it }, label = { Text("Username") })
        TextField(value = password, onValueChange = { password = it }, label = { Text("Password") }, visualTransformation = PasswordVisualTransformation())
        Text(
            text = "¿Olvidaste tu contraseña?",
            color = Color.Blue,
            textDecoration = TextDecoration.Underline,
            modifier = Modifier
                .padding(top = 8.dp)
                .clickable { onSuccess() }
        )
        Button(onClick = { viewModel.login(email, password) }) {
            Text("Login")
        }

        user?.let {
            Text("Bienvenido, ${it.UserName}")
        }

        error?.let {
            Text(it, color = Color.Red)
        }
    }
}



