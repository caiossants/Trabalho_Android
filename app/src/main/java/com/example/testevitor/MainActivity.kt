package com.example.testevitor

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.navigation.compose.rememberNavController
import androidx.room.Room
import com.example.testevitor.data.local.AppDatabase
import com.example.testevitor.data.remote.RetrofitInstance
import com.example.testevitor.repository.FootballRepository
import com.example.testevitor.ui.theme.navigation.AppNavGraph
import com.example.testevitor.viewmodel.FootballViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = Room.databaseBuilder(applicationContext, AppDatabase::class.java, "futebol-db")
            .fallbackToDestructiveMigration()
            .build()
        val repository = FootballRepository(RetrofitInstance.api, db.teamDao(), db.guessDao())
        val viewModel = FootballViewModel(repository)

        setContent {
            val navController = rememberNavController()
            MaterialTheme {
                AppNavGraph(navController, viewModel)
            }
        }
    }
}
