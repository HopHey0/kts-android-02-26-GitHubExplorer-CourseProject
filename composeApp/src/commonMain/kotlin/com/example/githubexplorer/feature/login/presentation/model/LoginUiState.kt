package com.example.githubexplorer.feature.login.presentation.model

data class LoginUiState(
    var username: String = "",
    var password: String = "",
    var isLoginButtonActive: Boolean = false,
    var isPasswordVisible: Boolean = false,
    var error: Boolean = false
)
