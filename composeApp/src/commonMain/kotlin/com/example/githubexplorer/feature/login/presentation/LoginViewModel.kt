package com.example.githubexplorer.feature.login.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.githubexplorer.feature.login.presentation.model.LoginUiEvent
import com.example.githubexplorer.feature.login.presentation.model.LoginUiState
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LoginViewModel: ViewModel() {

    private val _loginUiState = MutableStateFlow(LoginUiState())
    val loginUiState = _loginUiState.asStateFlow()

    private val _events = MutableSharedFlow<LoginUiEvent>()
    val events = _events.asSharedFlow()

    private val regexStr = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)+\$"

    fun onLoginButtonClick(){
        viewModelScope.launch {
            if (true){
                _events.emit(LoginUiEvent.LoginSuccessEvent())
            }
        }
    }

    fun onUsernameChanged(input: String){
        _loginUiState.update {
            val emailValidation = checkIfEmailIsInvalid(input)
            it.copy(
                username = input,
                error = emailValidation,
                isLoginButtonActive = input.isNotBlank() && it.password.isNotBlank() && (!emailValidation)
                )
        }
    }

    fun onPasswordChanged(input: String){
        _loginUiState.update {
            it.copy(
                password = input,
                isLoginButtonActive = input.isNotBlank() && it.username.isNotBlank() && (!it.error)
                )
        }
    }

    fun onPasswordVisibilityChanged(){
        _loginUiState.update { it.copy(isPasswordVisible = !it.isPasswordVisible) }
    }

    fun checkIfEmailIsInvalid(input: String): Boolean{
        return input.isNotBlank() && !input.matches(regexStr.toRegex())
    }
}