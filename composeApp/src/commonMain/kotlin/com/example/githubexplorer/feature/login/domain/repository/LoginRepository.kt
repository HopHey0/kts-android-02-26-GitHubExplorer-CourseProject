package com.example.githubexplorer.feature.login.domain.repository

import com.example.githubexplorer.feature.login.presentation.model.LoginUiEvent

interface LoginRepository {
    fun login(username: String, password: String): Result<LoginUiEvent.LoginSuccessEvent>
}