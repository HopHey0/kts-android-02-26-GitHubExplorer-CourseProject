package com.example.githubexplorer.feature.login.domain.repository

import com.example.githubexplorer.feature.login.presentation.model.LoginUiEvent
import kotlin.random.Random

class LoginRepositoryImpl: LoginRepository {
    override fun login(
        username: String,
        password: String
    ): Result<LoginUiEvent.LoginSuccessEvent> {
        if (Random.nextBoolean()){
            return Result.success(LoginUiEvent.LoginSuccessEvent())
        } else {
            return Result.failure(IllegalStateException("No matches"))
        }
    }
}