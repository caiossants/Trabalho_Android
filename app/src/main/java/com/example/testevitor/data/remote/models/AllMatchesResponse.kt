package com.example.testevitor.data.remote.models

// Representa a resposta completa da API para todas as partidas
data class AllMatchesResponse(
    // A API retorna um mapa onde a chave é o nome da rodada (ex: "1ª Rodada")
    // e o valor é uma lista de partidas daquela rodada.
    val partidas: Map<String, List<Match>>
)
