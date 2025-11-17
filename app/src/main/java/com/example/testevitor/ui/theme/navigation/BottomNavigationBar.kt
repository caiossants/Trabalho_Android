package com.example.testevitor.ui.theme.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavController

// Data class para representar um item da barra de navegação
data class BottomNavItem(val label: String, val icon: ImageVector, val route: String)

@Composable
fun BottomNavigationBar(navController: NavController) {
    val items = listOf(
        BottomNavItem("Times", Icons.Default.Home, "home"),
        BottomNavItem("Tabela", Icons.Default.List, "league_table"),
        BottomNavItem("Partidas", Icons.Default.DateRange, "matches"),
        BottomNavItem("Favoritos", Icons.Default.Star, "favorites")
    )

    NavigationBar {
        items.forEach { item ->
            NavigationBarItem(
                icon = { Icon(item.icon, contentDescription = item.label) },
                label = { Text(item.label) },
                selected = navController.currentDestination?.route == item.route,
                onClick = {
                    navController.navigate(item.route) {
                        // Evita empilhar a mesma tela várias vezes
                        launchSingleTop = true
                    }
                }
            )
        }
    }
}
