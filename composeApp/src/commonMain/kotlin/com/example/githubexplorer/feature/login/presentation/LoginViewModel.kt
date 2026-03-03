package com.example.githubexplorer.feature.login.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.githubexplorer.feature.login.domain.repository.LoginRepository
import com.example.githubexplorer.feature.login.domain.repository.LoginRepositoryImpl
import com.example.githubexplorer.feature.login.domain.usecase.LoginUseCase
import com.example.githubexplorer.feature.login.presentation.model.LoginUiEvent
import com.example.githubexplorer.feature.login.presentation.model.LoginUiState
import io.github.aakira.napier.Napier
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LoginViewModel(
    private val loginUseCase: LoginUseCase = LoginUseCase(LoginRepositoryImpl())
): ViewModel() {

    private val _loginUiState = MutableStateFlow(LoginUiState())
    val loginUiState = _loginUiState.asStateFlow()
    private val _events = MutableSharedFlow<LoginUiEvent>()
    val events = _events.asSharedFlow()

    private val regexStr = "^[A-Za-z0-9._%+-]+@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)+\$"

    fun onLoginButtonClick(){
        val username = _loginUiState.value.username
        val password = _loginUiState.value.password
        val result = loginUseCase.invoke(username, password)
        viewModelScope.launch {
            result.fold(
                onSuccess = { _events.emit(it) },
                onFailure = { }
            )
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