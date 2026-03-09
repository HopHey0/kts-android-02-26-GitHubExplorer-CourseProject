package com.example.githubexplorer.feature.repoList.domain.model

import com.example.githubexplorer.feature.repoList.data.model.RemoteUser

data class RepoItem(
    val id: Long,
    val fullName: String,
    val description: String,
    val starGazers: Int,
    val author: UserItem,
    val language: String
)


//val repoListExample = listOf(
//    RepoItem(
//        id = 1,
//        fullName = "kts-android-02-26-GitHubExplorer-CourseProject",
//        description = "KMP Course Project for KTS Metaclass",
//        starGazers = 0,
//        language = "Kotlin",
//        author = "HopHey0"
//    ),
//    RepoItem(
//        id = 2,
//        fullName = "kts-android-02-26-HomeWork2",
//        description = "KMP homework for KTS Metaclass",
//        starGazers = 1,
//        language = "Kotlin",
//        author = "HopHey0"
//    ),
//    RepoItem(
//        id = 3,
//        fullName = "kts-android-02-26-HomeWork1",
//        description = "KMP homework for KTS Metaclass",
//        starGazers = 1,
//        language = "Kotlin",
//        author = "HopHey0"
//    ))
