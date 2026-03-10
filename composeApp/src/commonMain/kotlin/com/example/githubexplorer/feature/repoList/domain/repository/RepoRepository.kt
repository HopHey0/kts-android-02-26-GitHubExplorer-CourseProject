package com.example.githubexplorer.feature.repoList.domain.repository

import com.example.githubexplorer.feature.repoList.data.model.RemoteRepo
import com.example.githubexplorer.feature.repoList.domain.model.RepoItem

interface RepoRepository {
    suspend fun getRepoList(query: String, page: Int): Result<List<RepoItem>>
}