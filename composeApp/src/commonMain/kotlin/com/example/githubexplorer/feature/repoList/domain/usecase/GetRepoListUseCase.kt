package com.example.githubexplorer.feature.repoList.domain.usecase

import com.example.githubexplorer.feature.repoList.domain.repository.RepoRepository
import com.example.githubexplorer.feature.repoList.domain.model.RepoItem

class GetRepoListUseCase(private val repoRepository: RepoRepository) {
    suspend fun invoke(query: String, page: Int): Result<List<RepoItem>>{
        return repoRepository.getRepoList(query, page)
    }
}