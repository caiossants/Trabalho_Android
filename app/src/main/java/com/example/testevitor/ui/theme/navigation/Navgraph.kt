package com.example.testevitor.ui.theme.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.testevitor.ui.theme.screens.FavoritesScreen
import com.example.testevitor.ui.theme.screens.GuessScreen
import com.example.testevitor.ui.theme.screens.GuessesListScreen
import com.example.testevitor.ui.theme.screens.HomeScreen
import com.example.testevitor.ui.theme.screens.LeagueTableScreen
import com.example.testevitor.ui.theme.screens.MatchesScreen
import com.example.testevitor.viewmodel.FootballViewModel
import com.example.testevitor.utils.shareText

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavGraph(navController: NavHostController, viewModel: FootballViewModel) {
    Scaffold(
        bottomBar = { BottomNavigationBar(navController) }
    ) { innerPadding ->
        NavHost(
            navController = navController, 
            startDestination = "home", 
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("home") {
                HomeScreen(viewModel, navController)
            }
            composable("favorites") {
                FavoritesScreen(viewModel, navController)
            }
            composable("guess") {
                val context = LocalContext.current
                GuessScreen(navController, viewModel) { guess ->
                    shareText(context, guess)
                }
            }
            composable("guesses_list") {
                GuessesListScreen(navController, viewModel)
            }
            composable("league_table") {
                LeagueTableScreen(navController, viewModel)
            }
            composable("matches") {
                MatchesScreen(navController, viewModel)
            }
        }
    }
}
