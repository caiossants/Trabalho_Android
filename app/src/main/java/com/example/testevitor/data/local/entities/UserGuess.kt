package com.example.testevitor.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class UserGuess(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val guessText: String // Armazena apenas o texto do palpite
)