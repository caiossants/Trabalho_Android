package com.example.testevitor.data.remote

import com.example.testevitor.data.remote.models.Championship
import com.example.testevitor.data.remote.models.LeaguePosition
import com.google.gson.JsonObject // Import genérico do GSON
import retrofit2.http.GET
import retrofit2.http.Path

interface FootballApi {

    @GET("campeonatos/{campeonato_id}")
    suspend fun getChampionshipDetails(
        @Path("campeonato_id") campeonatoId: Int = 10
    ): Championship

    @GET("campeonatos/{campeonato_id}/tabela")
    suspend fun getLeagueTable(
        @Path("campeonato_id") campeonatoId: Int = 10
    ): List<LeaguePosition>

    // Retorna um objeto JSON genérico para análise manual
    @GET("campeonatos/{campeonato_id}/partidas")
    suspend fun getMatches(
        @Path("campeonato_id") campeonatoId: Int = 10
    ): JsonObject
}
