package com.example.testevitor.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class FavoriteTeam(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val teamId: Int,
    val name: String,
    val logoUrl: String
)
