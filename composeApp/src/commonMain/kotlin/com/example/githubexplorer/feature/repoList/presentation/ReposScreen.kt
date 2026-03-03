package com.example.githubexplorer.feature.repoList.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import githubexplorer.composeapp.generated.resources.Res
import githubexplorer.composeapp.generated.resources.topAppBarStr
import org.jetbrains.compose.resources.stringResource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReposScreen(
    modifier: Modifier = Modifier,
    reposListViewModel: ReposListViewModel = viewModel { ReposListViewModel() },
){
    val repoListState = reposListViewModel.repoListUiState.collectAsStateWithLifecycle()

    Scaffold (
        modifier = modifier.fillMaxSize(),
        topBar = { TopAppBar(title = { Text(text = stringResource(Res.string.topAppBarStr)) }) },
        contentWindowInsets = WindowInsets()
    ){
        contentPadding ->
        LazyColumn (
            modifier = Modifier.fillMaxSize()
                .padding(contentPadding),
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                bottom = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()
            ),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(items = repoListState.value.repoList, key = { it.id }) {item ->
                RepoRow(item)
            }
        }
    }
}

@Composable
@Preview(showSystemUi = true)
fun ReposScreenPreview(){
    MaterialTheme{
        ReposScreen()
    }
}