package com.example.testevitor.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import androidx.room.Delete
import com.example.testevitor.data.local.entities.FavoriteTeam

@Dao
interface TeamDao {
    @Insert
    suspend fun insert(team: FavoriteTeam)

    @Query("SELECT * FROM FavoriteTeam")
    suspend fun getAll(): List<FavoriteTeam>

    @Update
    suspend fun update(team: FavoriteTeam)

    @Delete
    suspend fun delete(team: FavoriteTeam)
}
