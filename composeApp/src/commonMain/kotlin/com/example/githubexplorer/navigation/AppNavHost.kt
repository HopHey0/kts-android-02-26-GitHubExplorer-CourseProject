package com.example.githubexplorer.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.githubexplorer.feature.login.presentation.LoginScreen
import com.example.githubexplorer.feature.login.presentation.LoginViewModel
import com.example.githubexplorer.feature.repoList.presentation.ReposListViewModel
import com.example.githubexplorer.feature.repoList.presentation.ReposScreen

@Composable
fun AppNavHost(
    navController: NavHostController = rememberNavController(),
    reposListViewModel: ReposListViewModel
) {
    NavHost(navController = navController, startDestination = Routes.RepoScreen.route) {
        composable(Routes.LoginScreen.route) {
            LoginScreen(
                onNavigateToReposScreen = {
                    navController.navigate(Routes.RepoScreen.route) {
                        popUpTo(Routes.LoginScreen.route) {
                            inclusive = true
                        }
                    }
                }
            )
        }
        composable(Routes.RepoScreen.route) {
            ReposScreen(reposListViewModel = reposListViewModel)
        }
    }
}