package com.example.githubexplorer.feature.repoList.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.githubexplorer.feature.repoList.domain.usecase.GetRepoListUseCase
import com.example.githubexplorer.feature.repoList.presentation.model.RepoListUiState
import io.github.aakira.napier.Napier
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import okio.IOException
import kotlin.coroutines.cancellation.CancellationException

@OptIn(FlowPreview::class)
class ReposListViewModel(
    private val getRepoListUseCase: GetRepoListUseCase
): ViewModel() {
    private val _repoListUiState = MutableStateFlow(RepoListUiState())
    val repoListUiState = _repoListUiState.asStateFlow()

    private val searchQueryFlow = MutableStateFlow("")

    private var refreshJob: Job? = null

    init {
        viewModelScope.launch {
            searchQueryFlow
                .debounce(1000L)
                .distinctUntilChanged()
                .filter { it.isNotEmpty() }
                .collectLatest { query ->
                    search(query)
                }
        }
    }

    fun onSearchQueryUpdate(newValue: String){
        searchQueryFlow.value = newValue
        if (newValue.isBlank()) {
            _repoListUiState.update { it.copy(searchQuery = newValue, repoList = emptyList()) }
        } else {
            _repoListUiState.update { it.copy(searchQuery = newValue) }
        }
    }

    fun onSearchQueryClear(){
        searchQueryFlow.value = ""
        _repoListUiState.update { it.copy(searchQuery = "", repoList = emptyList()) }
    }

    fun onListRefresh(){
        refreshJob?.cancel()
        refreshJob = viewModelScope.launch {
            if (_repoListUiState.value.searchQuery.isNotBlank()) {
                search(_repoListUiState.value.searchQuery)
            }
        }
    }

    fun loadNextPage() {
        if (_repoListUiState.value.isLoadingMore || !_repoListUiState.value.hasMore) return

        viewModelScope.launch {
            val currentState = _repoListUiState.value
            _repoListUiState.update { it.copy(isLoadingMore = true) }

            getRepoListUseCase.invoke(
                query = currentState.searchQuery,
                page = currentState.currentPage + 1
            ).onSuccess { newRepos ->
                _repoListUiState.update {
                    val combined = (it.repoList + newRepos).distinctBy { repo -> repo.id }
                    it.copy(
                        isLoadingMore = false,
                        repoList = combined,
                        currentPage = it.currentPage + 1,
                        hasMore = newRepos.size == 30
                    )
                }
            }.onFailure { e ->
                if (e is CancellationException) throw e
                Napier.e("Search error", e, tag = "Network")
                val errorMsg = if (e is IOException) "Troubles with connection" else e.message
                _repoListUiState.update {
                    it.copy(
                        isLoadingMore = false,
                        error = errorMsg ?: "Unknown error"
                    )
                }
            }
        }
    }

    private suspend fun search(query: String) {
        _repoListUiState.update {
            it.copy(isLoading = true, error = null, repoList = emptyList(), currentPage = 1, hasMore = true)
        }
        getRepoListUseCase.invoke(
            query = query,
            _repoListUiState.value.currentPage
            )
        .onSuccess { repos ->
            _repoListUiState.update { it.copy(isLoading = false, repoList = repos) }
        }
        .onFailure { e ->
            if (e is CancellationException) throw e
            Napier.e("Search error", e, tag = "Network")
            val errorMsg = if (e is IOException) "Troubles with connection" else e.message
            _repoListUiState.update {
                it.copy(
                    isLoading = false,
                    repoList = emptyList(),
                    error = errorMsg ?: "Unknown error"
                )
            }
        }
    }
}