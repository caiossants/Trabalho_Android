package com.example.testevitor.ui.theme.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import coil.ImageLoader
import coil.decode.SvgDecoder
import com.example.testevitor.ui.theme.components.TeamCard
import com.example.testevitor.viewmodel.FootballViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(viewModel: FootballViewModel, navController: NavHostController) {
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }
    val context = LocalContext.current
    var showMenu by remember { mutableStateOf(false) }

    val imageLoader = ImageLoader.Builder(context)
        .components { add(SvgDecoder.Factory()) }
        .build()

    LaunchedEffect(Unit) {
        viewModel.loadInitialData()
        viewModel.loadFavorites()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(viewModel.championship.value?.name ?: "Times") },
                actions = {
                    IconButton(onClick = { showMenu = true }) {
                        Icon(Icons.Default.MoreVert, contentDescription = "Mais opções")
                    }
                    DropdownMenu(
                        expanded = showMenu,
                        onDismissRequest = { showMenu = false }
                    ) {
                        DropdownMenuItem(
                            text = { Text("Fazer Palpite") },
                            onClick = { 
                                navController.navigate("guess") 
                                showMenu = false
                            }
                        )
                        DropdownMenuItem(
                            text = { Text("Meus Palpites") },
                            onClick = { 
                                navController.navigate("guesses_list") 
                                showMenu = false
                            }
                        )
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) }
    ) { innerPadding ->
        val errorMessage = viewModel.error.value
        val teams = viewModel.teams.value
        val favoriteIds = viewModel.favorites.value.map { it.teamId }.toSet()

        Column(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
            if (errorMessage != null) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(text = errorMessage, color = Color.Red, modifier = Modifier.padding(16.dp))
                }
            } else if (teams.isEmpty() && errorMessage == null) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    CircularProgressIndicator()
                }
            } else {
                LazyColumn {
                    items(teams) { team ->
                        val isFavorite = team.id in favoriteIds
                        TeamCard(
                            team = team,
                            isFavorite = isFavorite,
                            onToggleFavorite = {
                                // 1. Chame a função do viewModel
                                viewModel.toggleFavorite(team)
                                // 2. Lance a snackbar com a mensagem correta baseada no estado ATUAL
                                scope.launch {
                                    snackbarHostState.showSnackbar(
                                        message = if (!isFavorite) "Time adicionado aos favoritos!" else "Time removido dos favoritos."
                                    )
                                }
                            },
                            imageLoader = imageLoader
                        )
                    }
                }
            }
        }
    }
}
