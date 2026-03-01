package com.example.githubexplorer.feature.login.domain.usecase

import com.example.githubexplorer.feature.login.domain.repository.LoginRepository
import com.example.githubexplorer.feature.login.presentation.model.LoginUiEvent

class LoginUseCase(private val loginRepository: LoginRepository) {
    fun invoke(username: String, password: String): Result<LoginUiEvent.LoginSuccessEvent>{
        return loginRepository.login(username, password)
    }
}