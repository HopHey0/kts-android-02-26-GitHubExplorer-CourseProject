package com.example.githubexplorer.feature.repoList.data

import com.example.githubexplorer.feature.repoList.data.model.RemoteRepo
import com.example.githubexplorer.feature.repoList.data.model.ServerItemsWrapper
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter

class GithubApi(private val httpClient: HttpClient) {

    suspend fun searchRepos(query: String): ServerItemsWrapper<RemoteRepo> {
        return httpClient.get("search/repositories") {
            parameter("q", query)
        }.body()
    }
}
