package com.example.karunadavanya.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.karunadavanya.model.Alert
import com.example.karunadavanya.utils.isValid
import com.google.firebase.database.*

@Composable
fun AlertScreen(navController: NavController) {

    val db = FirebaseDatabase.getInstance().reference
    val alerts = remember { mutableStateListOf<Alert>() }

    LaunchedEffect(Unit) {
        db.child("alerts").addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                alerts.clear()
                for (data in snapshot.children) {
                    val alert = data.getValue(Alert::class.java)
                    if (alert != null && isValid(alert)) {
                        alerts.add(alert)
                    }
                }
            }

            override fun onCancelled(error: DatabaseError) {}
        })
    }

    Scaffold(
        topBar = { AppTopBar("Live Alerts", navController) },
        bottomBar = { BottomNavBar(navController, "alerts") }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Live Updates",
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )

                Button(
                    onClick = { navController.navigate("report") },
                    colors = ButtonDefaults.buttonColors(containerColor = androidx.compose.ui.graphics.Color.Red)
                ) {
                    Text("+ Report")
                }
            }

            Spacer(Modifier.height(16.dp))

            LazyColumn {
                items(alerts) { alert ->
                    AlertCard(alert)
                }
            }
        }
    }
}

@Composable
fun AlertCard(alert: Alert) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = "🚨 ${alert.animal} spotted",
                fontWeight = FontWeight.Bold,
                style = MaterialTheme.typography.titleLarge
            )
            Text("👤 Reported by ${alert.reporter}")
            Text("📍 ${alert.location}")
        }
    }
}