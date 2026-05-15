package com.example.karunadavanya.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.karunadavanya.R
import com.example.karunadavanya.utils.AudioPlayer

@Composable
fun SoundScreen(navController: NavController) {

    val context = LocalContext.current

    Scaffold(
        topBar = { AppTopBar("Forest Sounds", navController) },
        bottomBar = { BottomNavBar(navController, "sounds") }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(20.dp)
        ) {

            SoundButton("🐘 Elephant Sound") {
                AudioPlayer.play(context, R.raw.elephant)
            }

            SoundButton("🐅 Tiger Sound") {
                AudioPlayer.play(context, R.raw.tiger)
            }

            SoundButton("🐆 Leopard Sound") {
                AudioPlayer.play(context, R.raw.leopard)
            }

            SoundButton("🐦 Morning Birds") {
                AudioPlayer.play(context, R.raw.birds)
            }
        }
    }
}

@Composable
fun SoundButton(text: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        Text(text)
    }
}