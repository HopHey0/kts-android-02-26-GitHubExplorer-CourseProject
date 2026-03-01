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

    private val regexStr = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)+\$"

    fun onUsernameChanged(input: String){
        _loginUiState.update {
            val emailValidation = checkIfEmailIsInvalid(input)
            it.copy(
                username = input,
                error = emailValidation,
                isLoginButtonActive = input.isNotBlank() && it.password.isNotBlank() && (emailValidation != "Email is invalid")
                )
        }
    }

    fun onPasswordChanged(input: String){
        _loginUiState.update {
            it.copy(
                password = input,
                isLoginButtonActive = input.isNotBlank() && it.username.isNotBlank() && (it.error != "Email is invalid")
                )
        }
    }

    fun onPasswordVisibilityChanged(){
        _loginUiState.update { it.copy(isPasswordVisible = !it.isPasswordVisible) }
    }

    fun checkIfEmailIsInvalid(input: String): String{
        return if (input.isNotBlank() && !input.matches(regexStr.toRegex())){
            "Email is invalid"
        } else {
            ""
        }
    }
}