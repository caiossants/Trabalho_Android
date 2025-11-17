package com.example.testevitor.ui.theme.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.testevitor.data.local.entities.UserGuess
import com.example.testevitor.viewmodel.FootballViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GuessScreen(navController: NavController, viewModel: FootballViewModel, onShare: (String) -> Unit) {
    var guess by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Fazer Palpite") },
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
        Column(modifier = Modifier.padding(innerPadding).padding(16.dp)) {
            TextField(
                value = guess,
                onValueChange = { guess = it },
                label = { Text("Seu palpite") },
                modifier = Modifier.fillMaxWidth()
            )
            Button(
                onClick = {
                    // Salva o palpite no banco de dados
                    viewModel.addGuess(UserGuess(guessText = guess))
                    // Executa a ação de compartilhar
                    onShare(guess)
                },
                modifier = Modifier.padding(top = 8.dp)
            ) {
                Text("Salvar e Compartilhar")
            }
        }
    }
}
