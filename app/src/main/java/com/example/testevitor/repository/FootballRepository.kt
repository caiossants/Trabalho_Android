package com.example.testevitor.repository

import com.example.testevitor.data.local.dao.GuessDao
import com.example.testevitor.data.local.dao.TeamDao
import com.example.testevitor.data.local.entities.FavoriteTeam
import com.example.testevitor.data.local.entities.UserGuess
import com.example.testevitor.data.remote.FootballApi
import com.example.testevitor.data.remote.models.Championship
import com.example.testevitor.data.remote.models.LeaguePosition
import com.example.testevitor.data.remote.models.Match
import com.example.testevitor.data.remote.models.Team
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class FootballRepository(
    private val api: FootballApi,
    private val teamDao: TeamDao,
    private val guessDao: GuessDao
) {
    suspend fun fetchChampionshipDetails(): Championship = api.getChampionshipDetails()

    suspend fun fetchLeagueTable(): List<LeaguePosition> = api.getLeagueTable()

    suspend fun fetchTeams(): List<Team> {
        return api.getLeagueTable().map { it.team }
    }

    suspend fun fetchMatches(): List<Match> {
        val response = api.getMatches()
        val gson = Gson()
        val allMatches = mutableListOf<Match>()

        val partidasObject = response.getAsJsonObject("partidas")
        
        // Extrai e converte a lista de partidas de "ida"
        if (partidasObject.has("ida")) {
            val idaArray = partidasObject.getAsJsonArray("ida")
            val idaListType = object : TypeToken<List<Match>>() {}.type
            val idaMatches: List<Match> = gson.fromJson(idaArray, idaListType)
            allMatches.addAll(idaMatches)
        }

        // Extrai e converte a lista de partidas de "volta"
        if (partidasObject.has("volta")) {
            val voltaArray = partidasObject.getAsJsonArray("volta")
            val voltaListType = object : TypeToken<List<Match>>() {}.type
            val voltaMatches: List<Match> = gson.fromJson(voltaArray, voltaListType)
            allMatches.addAll(voltaMatches)
        }

        return allMatches
    }

    suspend fun saveFavorite(team: FavoriteTeam) = teamDao.insert(team)
    suspend fun getFavorites(): List<FavoriteTeam> = teamDao.getAll()
    suspend fun removeFavorite(team: FavoriteTeam) = teamDao.delete(team)

    suspend fun saveGuess(guess: UserGuess) = guessDao.insert(guess)
    suspend fun getGuesses(): List<UserGuess> = guessDao.getAll()
}
