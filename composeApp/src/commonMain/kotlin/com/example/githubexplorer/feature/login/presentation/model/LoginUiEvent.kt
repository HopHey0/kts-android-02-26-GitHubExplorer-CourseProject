package com.example.githubexplorer.feature.login.presentation.model

sealed class LoginUiEvent {
    class LoginSuccessEvent(): LoginUiEvent()
}