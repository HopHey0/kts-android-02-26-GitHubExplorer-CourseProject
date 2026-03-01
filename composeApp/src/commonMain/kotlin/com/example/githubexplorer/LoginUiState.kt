package com.example.githubexplorer

data class LoginUiState(
    val username: String = "",
    val password: String = "",
    val isLoginButtonActive: Boolean = false,
    val isPasswordVisible: Boolean = false,
    val error: String = ""
)
