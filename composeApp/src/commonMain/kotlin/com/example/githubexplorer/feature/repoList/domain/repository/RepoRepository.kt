package com.example.githubexplorer.feature.repoList.domain.repository

import com.example.githubexplorer.feature.repoList.presentation.model.RepoItem

interface RepoRepository {
    fun getRepoList(): List<RepoItem>
}