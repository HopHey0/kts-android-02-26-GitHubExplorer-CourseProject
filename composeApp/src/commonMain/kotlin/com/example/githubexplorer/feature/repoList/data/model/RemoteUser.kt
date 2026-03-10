package com.example.githubexplorer.feature.repoList.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RemoteUser(
    @SerialName("id")
    val id: Long,
    @SerialName("login")
    val username: String,
    @SerialName("avatar_url")
    val avatarUrl: String
)
