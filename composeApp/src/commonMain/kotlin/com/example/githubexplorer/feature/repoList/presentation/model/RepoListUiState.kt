package com.example.githubexplorer.feature.repoList.presentation.model

import com.example.githubexplorer.feature.repoList.domain.model.RepoItem

data class RepoListUiState(
    val repoList: List<RepoItem> = emptyList(),
    val searchQuery: String = "",
    val isLoading : Boolean = false,
    val error: String? = null
)
