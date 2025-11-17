package com.example.testevitor.data.remote.models

import com.google.gson.annotations.SerializedName

data class Match(
    @SerializedName("partida_id")
    val id: Int,
    @SerializedName("time_mandante")
    val homeTeam: Team,
    @SerializedName("time_visitante")
    val awayTeam: Team,
    @SerializedName("placar")
    val score: String?, // Alterado para aceitar nulo
    @SerializedName("data_realizacao")
    val date: String? // Alterado para aceitar nulo
)
