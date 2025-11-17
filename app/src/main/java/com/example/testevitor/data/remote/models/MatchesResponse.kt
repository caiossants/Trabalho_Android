package com.example.testevitor.data.remote.models

import com.google.gson.annotations.SerializedName

// Objeto principal da resposta da API, que contém o objeto de rodadas
data class MatchesResponse(
    @SerializedName("partidas")
    val rounds: Rounds
)
