package com.example.githubexplorer.feature.repoList.domain.usecase

import com.example.githubexplorer.feature.repoList.domain.repository.RepoRepository
import com.example.githubexplorer.feature.repoList.presentation.model.RepoItem

class GetRepoListUseCase(private val repoRepository: RepoRepository) {
    fun invoke(): List<RepoItem>{
        return repoRepository.getRepoList()
    }
}