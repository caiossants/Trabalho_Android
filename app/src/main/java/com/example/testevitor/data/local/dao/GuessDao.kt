package com.example.testevitor.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import androidx.room.Delete
import com.example.testevitor.data.local.entities.UserGuess

@Dao
interface GuessDao {
    @Insert
    suspend fun insert(guess: UserGuess)

    @Query("SELECT * FROM UserGuess")
    suspend fun getAll(): List<UserGuess>

    @Update
    suspend fun update(guess: UserGuess)

    @Delete
    suspend fun delete(guess: UserGuess)
}
