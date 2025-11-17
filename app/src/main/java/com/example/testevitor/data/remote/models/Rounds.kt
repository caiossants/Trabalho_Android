package com.example.testevitor.data.remote.models

// Representa o objeto que contém as listas de partidas de ida e volta
data class Rounds(
    val ida: List<Match>?,
    val volta: List<Match>?
)
