package com.example.githubexplorer.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class Routes(val route: String) {
    @Serializable
    object LoginScreen: Routes("login")
    object RepoScreen: Routes("repoList")
}