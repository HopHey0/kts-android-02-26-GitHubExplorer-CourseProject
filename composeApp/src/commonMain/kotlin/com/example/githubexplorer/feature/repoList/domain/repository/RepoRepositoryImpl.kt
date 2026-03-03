package com.example.githubexplorer.feature.repoList.domain.repository

import com.example.githubexplorer.feature.repoList.presentation.model.RepoItem
import com.example.githubexplorer.feature.repoList.presentation.model.repoListExample

class RepoRepositoryImpl: RepoRepository {
    override fun getRepoList(): List<RepoItem> {
        return repoListExample
    }
}