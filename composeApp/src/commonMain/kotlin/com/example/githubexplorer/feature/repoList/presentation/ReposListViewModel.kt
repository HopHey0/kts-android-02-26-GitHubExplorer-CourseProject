package com.example.githubexplorer.feature.repoList.presentation

import androidx.lifecycle.ViewModel
import com.example.githubexplorer.feature.repoList.domain.repository.RepoRepository
import com.example.githubexplorer.feature.repoList.domain.repository.RepoRepositoryImpl
import com.example.githubexplorer.feature.repoList.domain.usecase.GetRepoListUseCase
import com.example.githubexplorer.feature.repoList.presentation.model.RepoListUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class ReposListViewModel(
    private val getRepoListUseCase: GetRepoListUseCase = GetRepoListUseCase(RepoRepositoryImpl())
): ViewModel() {
    private val _repoListUiState = MutableStateFlow(RepoListUiState(repoList = getRepoListUseCase.invoke()))
    val repoListUiState = _repoListUiState.asStateFlow()
}