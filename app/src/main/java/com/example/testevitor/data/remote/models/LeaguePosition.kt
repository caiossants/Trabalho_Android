package com.example.testevitor.data.remote.models

import com.google.gson.annotations.SerializedName

data class LeaguePosition(
    @SerializedName("posicao")
    val position: Int,
    @SerializedName("pontos")
    val points: Int,
    @SerializedName("time")
    val team: Team,
    @SerializedName("jogos")
    val gamesPlayed: Int,
    @SerializedName("vitorias")
    val wins: Int,
    @SerializedName("empates")
    val draws: Int,
    @SerializedName("derrotas")
    val losses: Int,
    @SerializedName("saldo_gols")
    val goalDifference: Int
)
