package com.example.testevitor.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.testevitor.data.local.dao.TeamDao
import com.example.testevitor.data.local.dao.GuessDao
import com.example.testevitor.data.local.entities.FavoriteTeam
import com.example.testevitor.data.local.entities.UserGuess


@Database(entities = [FavoriteTeam::class, UserGuess::class], version = 2) // Versão incrementada para 2
abstract class AppDatabase : RoomDatabase() {
    abstract fun teamDao(): TeamDao
    abstract fun guessDao(): GuessDao
}
