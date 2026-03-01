package com.example.githubexplorer

import androidx.lifecycle.ViewModel
import io.github.aakira.napier.DebugAntilog
import io.github.aakira.napier.Napier
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class LoginViewModel: ViewModel() {

    private val _loginUiState = MutableStateFlow<LoginUiState>(LoginUiState())
    val loginUiState = _loginUiState.asStateFlow()

    fun onUsernameChanged(input: String){
        _loginUiState.update { it.copy(username = input) }
        onLoginButtonVisibilityChanged()
    }

    fun onPasswordChanged(input: String){
        _loginUiState.update { it.copy(password = input) }
        onLoginButtonVisibilityChanged()
    }

    fun onPasswordVisibilityChanged(){
        _loginUiState.update { it.copy(isPasswordVisible = !it.isPasswordVisible) }
    }

    fun onLoginButtonVisibilityChanged(){
        if (_loginUiState.value.username.isNotBlank() && _loginUiState.value.password.isNotBlank()) {
            _loginUiState.update {
                it.copy(isLoginButtonActive = true)
            }
        } else {
            _loginUiState.update {
                it.copy(isLoginButtonActive = false)
            }
        }
    }

    fun checkIfEmailIsValid(){
        Napier.base(DebugAntilog())
        val regex = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}\$\n"
        _loginUiState.update {
            it.copy(isEmailValid = it.username.matches(regex.toRegex()))
        }
        Napier.e(message = "${_loginUiState.value.isEmailValid}", tag = "HERE!!!")
    }
}