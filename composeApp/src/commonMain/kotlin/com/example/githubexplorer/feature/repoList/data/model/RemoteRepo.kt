package com.example.githubexplorer.feature.repoList.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RemoteRepo(
    @SerialName("id")
    val id: Long,
    @SerialName("name")
    val fullName: String,
    @SerialName("description")
    val description: String?,
    @SerialName("stargazers_count")
    val starGazers: Int,
    @SerialName("owner")
    val author: RemoteUser,
    @SerialName("language")
    val language: String?
)
