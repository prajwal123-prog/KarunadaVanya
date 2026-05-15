package com.example.karunadavanya.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

val ForestDark = Color(0xFF005C46)
val ForestGreen = Color(0xFF00B889)
val SoftGreen = Color(0xFFE9FFF5)
val CardWhite = Color(0xFFFFFFFF)

@Composable
fun AppTopBar(
    title: String,
    navController: NavController? = null
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(ForestDark)
            .padding(horizontal = 16.dp, vertical = 18.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = title,
            color = Color.White,
            style = MaterialTheme.typography.titleLarge
        )

        Text(
            text = "🍃",
            style = MaterialTheme.typography.titleLarge
        )
    }
}

@Composable
fun BottomNavBar(navController: NavController, selected: String) {
    NavigationBar(
        containerColor = ForestDark,
        tonalElevation = 8.dp
    ) {
        NavigationBarItem(
            selected = selected == "home",
            onClick = { navController.navigate("home") },
            icon = { Icon(Icons.Outlined.Home, null) },
            label = { Text("HOME") },
            colors = navColors()
        )

        NavigationBarItem(
            selected = selected == "wiki",
            onClick = { navController.navigate("wiki") },
            icon = { Icon(Icons.Outlined.MenuBook, null) },
            label = { Text("WIKI") },
            colors = navColors()
        )

        NavigationBarItem(
            selected = selected == "alerts",
            onClick = { navController.navigate("alerts") },
            icon = { Icon(Icons.Outlined.Warning, null) },
            label = { Text("ALERTS") },
            colors = navColors()
        )

        NavigationBarItem(
            selected = selected == "safety",
            onClick = { navController.navigate("guide") },
            icon = { Icon(Icons.Outlined.Shield, null) },
            label = { Text("SAFETY") },
            colors = navColors()
        )

        NavigationBarItem(
            selected = selected == "sounds",
            onClick = { navController.navigate("sounds") },
            icon = { Icon(Icons.Outlined.VolumeUp, null) },
            label = { Text("SOUNDS") },
            colors = navColors()
        )
    }
}

@Composable
fun navColors() = NavigationBarItemDefaults.colors(
    selectedIconColor = ForestGreen,
    selectedTextColor = ForestGreen,
    unselectedIconColor = Color.White,
    unselectedTextColor = Color.White,
    indicatorColor = ForestDark
)

@Composable
fun ForestBackground(content: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFFF6FFF9), Color.White)
                )
            )
            .padding(16.dp),
        content = content
    )
}