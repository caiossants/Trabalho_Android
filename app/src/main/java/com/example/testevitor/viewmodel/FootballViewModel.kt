package com.example.testevitor.viewmodel

import android.util.Log
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.testevitor.data.local.entities.FavoriteTeam
import com.example.testevitor.data.local.entities.UserGuess
import com.example.testevitor.data.remote.models.Championship
import com.example.testevitor.data.remote.models.LeaguePosition
import com.example.testevitor.data.remote.models.Match
import com.example.testevitor.data.remote.models.Team
import com.example.testevitor.repository.FootballRepository
import kotlinx.coroutines.launch

class FootballViewModel(
    private val repository: FootballRepository
) : ViewModel() {

    private val _isLoading = mutableStateOf(false)
    val isLoading: State<Boolean> = _isLoading

    private val _championship = mutableStateOf<Championship?>(null)
    val championship: State<Championship?> = _championship

    private val _leagueTable = mutableStateOf<List<LeaguePosition>>(emptyList())
    val leagueTable: State<List<LeaguePosition>> = _leagueTable

    private val _matches = mutableStateOf<List<Match>>(emptyList())
    val matches: State<List<Match>> = _matches

    private val _teams = mutableStateOf<List<Team>>(emptyList())
    val teams: State<List<Team>> = _teams

    private val _favorites = mutableStateOf<List<FavoriteTeam>>(emptyList())
    val favorites: State<List<FavoriteTeam>> = _favorites

    private val _guesses = mutableStateOf<List<UserGuess>>(emptyList())
    val guesses: State<List<UserGuess>> = _guesses

    private val _error = mutableStateOf<String?>(null)
    val error: State<String?> = _error

    fun loadInitialData() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                _championship.value = repository.fetchChampionshipDetails()
                _teams.value = repository.fetchTeams()
                _error.value = null
            } catch (e: Exception) {
                Log.e("FootballViewModel", "Erro ao carregar dados iniciais", e)
                _error.value = "Falha ao carregar os dados. Verifique sua conexão."
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun loadLeagueTable() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                _leagueTable.value = repository.fetchLeagueTable()
                _error.value = null
            } catch (e: Exception) {
                Log.e("FootballViewModel", "Erro ao carregar a tabela", e)
                _error.value = "Falha ao carregar a tabela de classificação."
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun loadMatches() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                _matches.value = repository.fetchMatches()
                _error.value = null
            } catch (e: Exception) {
                Log.e("FootballViewModel", "Erro ao carregar as partidas", e)
                _error.value = "Falha ao carregar as partidas."
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun toggleFavorite(team: Team) {
        viewModelScope.launch {
            val favorite = favorites.value.find { it.teamId == team.id }
            if (favorite != null) {
                repository.removeFavorite(favorite)
            } else {
                val newFavorite = FavoriteTeam(
                    teamId = team.id,
                    name = team.name ?: "Nome desconhecido",
                    logoUrl = team.logo ?: ""
                )
                repository.saveFavorite(newFavorite)
            }
            _favorites.value = repository.getFavorites()
        }
    }

    fun removeFavorite(favoriteTeam: FavoriteTeam) {
        viewModelScope.launch {
            repository.removeFavorite(favoriteTeam)
            _favorites.value = repository.getFavorites()
        }
    }

    fun addGuess(guess: UserGuess) {
        viewModelScope.launch {
            repository.saveGuess(guess)
        }
    }

    fun loadFavorites() {
        viewModelScope.launch {
            _favorites.value = repository.getFavorites()
        }
    }

    fun loadGuesses() {
        viewModelScope.launch {
            _guesses.value = repository.getGuesses()
        }
    }
}
