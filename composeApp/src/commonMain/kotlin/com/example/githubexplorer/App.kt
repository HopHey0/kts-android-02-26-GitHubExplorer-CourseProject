package com.example.githubexplorer

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.githubexplorer.feature.login.presentation.LoginViewModel
import com.example.githubexplorer.feature.repoList.data.RepoRepositoryImpl
import com.example.githubexplorer.feature.repoList.domain.usecase.GetRepoListUseCase
import com.example.githubexplorer.feature.repoList.presentation.ReposListViewModel
import com.example.githubexplorer.navigation.AppNavHost
import org.jetbrains.compose.resources.painterResource

import githubexplorer.composeapp.generated.resources.Res
import githubexplorer.composeapp.generated.resources.compose_multiplatform
import io.github.aakira.napier.DebugAntilog
import io.github.aakira.napier.Napier

@Composable
@Preview
fun App() {
    MaterialTheme {
        Napier.base(DebugAntilog())
        val reposListViewModel = viewModel { ReposListViewModel(GetRepoListUseCase(RepoRepositoryImpl())) }
        AppNavHost(reposListViewModel = reposListViewModel)
    }
}