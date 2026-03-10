package com.example.githubexplorer.feature.repoList.data

import com.example.githubexplorer.feature.repoList.domain.model.RepoItem
import com.example.githubexplorer.feature.repoList.domain.model.UserItem
import com.example.githubexplorer.feature.repoList.domain.repository.RepoRepository

class RepoRepositoryImpl: RepoRepository {

    private val githubApi = GithubApi(Networking.httpClient)

    override suspend fun getRepoList(query: String, page: Int): Result<List<RepoItem>> {
        return runCatching {
            val remoteRepoList = githubApi.searchRepos(query = query, page = page).items

            if (remoteRepoList.isEmpty()) throw IllegalStateException("No repo with such name was found")

            remoteRepoList.map { remoteRepo ->
                RepoItem(
                    remoteRepo.id,
                    remoteRepo.fullName,
                    (remoteRepo.description ?: ""),
                    remoteRepo.starGazers,
                    UserItem(
                        remoteRepo.author.id,
                        remoteRepo.author.username,
                        remoteRepo.author.avatarUrl
                    ),
                    (remoteRepo.language ?: "")
                )
            }
        }
    }
}