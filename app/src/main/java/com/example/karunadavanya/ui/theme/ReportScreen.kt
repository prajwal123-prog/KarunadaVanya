package com.example.karunadavanya.ui

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.karunadavanya.model.Alert
import com.google.firebase.database.FirebaseDatabase

@Composable
fun ReportScreen(navController: NavController) {

    val context = LocalContext.current

    var animal by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("") }
    var reporter by remember { mutableStateOf("Prajwal") }

    Scaffold(
        topBar = { AppTopBar("Report Movement", navController) },
        bottomBar = { BottomNavBar(navController, "alerts") }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(24.dp)
        ) {

            Text("Report Movement", style = MaterialTheme.typography.headlineMedium)

            Spacer(Modifier.height(24.dp))

            OutlinedTextField(
                value = animal,
                onValueChange = { animal = it },
                label = { Text("Animal Sighted") },
                placeholder = { Text("Tiger / Elephant / Leopard") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(16.dp))

            OutlinedTextField(
                value = location,
                onValueChange = { location = it },
                label = { Text("Location Details") },
                placeholder = { Text("Enter landmark / village name") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(16.dp))

            OutlinedTextField(
                value = reporter,
                onValueChange = { reporter = it },
                label = { Text("Reporting As") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(28.dp))

            Button(
                onClick = {
                    if (animal.isBlank() || location.isBlank() || reporter.isBlank()) {
                        Toast.makeText(context, "Fill all details", Toast.LENGTH_SHORT).show()
                        return@Button
                    }

                    val alert = Alert(
                        animal = animal,
                        location = location,
                        reporter = reporter
                    )

                    FirebaseDatabase.getInstance()
                        .reference
                        .child("alerts")
                        .push()
                        .setValue(alert)

                    Toast.makeText(context, "Alert posted", Toast.LENGTH_SHORT).show()
                    navController.navigate("alerts")
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = androidx.compose.ui.graphics.Color.Red)
            ) {
                Text("Post Alert Now")
            }
        }
    }
}