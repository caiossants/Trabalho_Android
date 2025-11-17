package com.example.testevitor.ui.theme.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.testevitor.viewmodel.FootballViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GuessesListScreen(navController: NavController, viewModel: FootballViewModel) {
    // Carrega os palpites ao entrar na tela
    LaunchedEffect(Unit) {
        viewModel.loadGuesses()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Meus Palpites Salvos") },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Voltar"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        val guesses = viewModel.guesses.value

        LazyColumn(modifier = Modifier.padding(innerPadding)) {
            items(guesses) {
                Card(modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)) {
                    Text(text = it.guessText, modifier = Modifier.padding(16.dp))
                }
            }
        }
    }
}
