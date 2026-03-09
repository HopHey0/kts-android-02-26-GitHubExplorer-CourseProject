package com.example.githubexplorer.feature.repoList.data.model

import kotlinx.serialization.Serializable

@Serializable
data class ServerItemsWrapper<T>(
    val items: List<T>
)