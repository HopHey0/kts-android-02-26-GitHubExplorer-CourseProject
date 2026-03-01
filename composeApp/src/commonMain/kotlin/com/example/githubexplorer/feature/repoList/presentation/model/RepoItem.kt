package com.example.githubexplorer.feature.repoList.presentation.model

data class RepoItem(
    val id: Int,
    val fullName: String,
    val description: String,
    val starGazers: Int,
    val profPic: String = "https://avatars.githubusercontent.com/u/147133630?v=4",
    val language: String,
    val author: String
)


val repoListExample = listOf(
    RepoItem(
        id = 1,
        fullName = "kts-android-02-26-GitHubExplorer-CourseProject",
        description = "KMP Course Project for KTS Metaclass",
        starGazers = 0,
        language = "Kotlin",
        author = "HopHey0"
    ),
    RepoItem(
        id = 2,
        fullName = "kts-android-02-26-HomeWork2",
        description = "KMP homework for KTS Metaclass",
        starGazers = 1,
        language = "Kotlin",
        author = "HopHey0"
    ),
    RepoItem(
        id = 3,
        fullName = "kts-android-02-26-HomeWork1",
        description = "KMP homework for KTS Metaclass",
        starGazers = 1,
        language = "Kotlin",
        author = "HopHey0"
    ))
