package com.example.githubexplorer.feature.login.presentation.model

data class LoginUiState(
    val username: String = "",
    val password: String = "",
    val isLoginButtonActive: Boolean = false,
    val isPasswordVisible: Boolean = false,
    val error: Boolean = false
)
