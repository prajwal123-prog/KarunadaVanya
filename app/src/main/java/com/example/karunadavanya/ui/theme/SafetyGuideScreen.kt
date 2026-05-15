package com.example.karunadavanya.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@Composable
fun SafetyGuideScreen(navController: NavController) {

    Scaffold(
        topBar = { AppTopBar("Safety Guide", navController) },
        bottomBar = { BottomNavBar(navController, "guide") }
    ) { padding ->

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            item {
                SafetyCard(
                    title = "🐘 Elephant Near Field",
                    subtitle = "ಆನೆ ಗದ್ದೆಯ ಬಳಿ ಕಂಡುಬಂದರೆ",
                    description = """
Do’s
1. Stay calm and keep a safe distance from the elephant.
2. Inform forest officials or local authorities immediately.
3. Use safe warning methods like drums or torches from a distance.
4. Move people and domestic animals away from the field safely.

ಮಾಡಬೇಕಾದವು
1. ಶಾಂತವಾಗಿರಿ ಮತ್ತು ಆನೆಯಿಂದ ಸುರಕ್ಷಿತ ಅಂತರವನ್ನು ಕಾಯ್ದುಕೊಳ್ಳಿ.
2. ತಕ್ಷಣ ಅರಣ್ಯ ಅಧಿಕಾರಿಗಳಿಗೆ ಅಥವಾ ಸ್ಥಳೀಯ ಅಧಿಕಾರಿಗಳಿಗೆ ಮಾಹಿತಿ ನೀಡಿ.
3. ದೂರದಿಂದ ಡೊಳ್ಳು ಅಥವಾ ಜ್ವಾಲೆಗಳಂತಹ ಸುರಕ್ಷಿತ ಎಚ್ಚರಿಕೆ ವಿಧಾನಗಳನ್ನು ಬಳಸಿ.
4. ಜನರು ಮತ್ತು ಸಾಕುಪ್ರಾಣಿಗಳನ್ನು ಸುರಕ್ಷಿತವಾಗಿ ಹೊಲದಿಂದ ದೂರಕ್ಕೆ ಕರೆದೊಯ್ಯಿರಿ.

Don’ts
1. Do not go close to the elephant or try to touch it.
2. Do not throw stones or objects at the elephant.
3. Do not make loud noises or sudden movements near it.
4. Do not block the elephant’s path or try to chase it alone.

ಮಾಡಬಾರದವು
1. ಆನೆಯ ಹತ್ತಿರ ಹೋಗಬೇಡಿ ಅಥವಾ ಮುಟ್ಟಲು ಪ್ರಯತ್ನಿಸಬೇಡಿ.
2. ಆನೆಯ ಮೇಲೆ ಕಲ್ಲು ಅಥವಾ ವಸ್ತುಗಳನ್ನು ಎಸೆಯಬೇಡಿ.
3. ಜೋರಾಗಿ ಶಬ್ದ ಮಾಡಬೇಡಿ ಅಥವಾ ಅಕಸ್ಮಾತ್ ಚಲನೆಗಳನ್ನು ಮಾಡಬೇಡಿ.
4. ಆನೆಯ ದಾರಿಯನ್ನು ತಡೆಯಬೇಡಿ ಅಥವಾ ಒಬ್ಬರೇ ಅದನ್ನು ಓಡಿಸಲು ಪ್ರಯತ್ನಿಸಬೇಡಿ.
                    """.trimIndent()
                )
            }

            item {
                SafetyCard(
                    title = "🐆 Leopard Sighting",
                    subtitle = "ಚಿರತೆ ಕಂಡುಬಂದರೆ",
                    description = """
Do’s
1. Stay calm and slowly move to a safe place without running.
2. Inform forest officials or local authorities immediately.
3. Keep children and domestic animals indoors and safe.
4. Maintain a safe distance and observe the leopard carefully.

ಮಾಡಬೇಕಾದವು
1. ಶಾಂತವಾಗಿರಿ ಮತ್ತು ಓಡದೆ ನಿಧಾನವಾಗಿ ಸುರಕ್ಷಿತ ಸ್ಥಳಕ್ಕೆ ಹೋಗಿರಿ.
2. ತಕ್ಷಣ ಅರಣ್ಯ ಅಧಿಕಾರಿಗಳಿಗೆ ಅಥವಾ ಸ್ಥಳೀಯ ಅಧಿಕಾರಿಗಳಿಗೆ ಮಾಹಿತಿ ನೀಡಿ.
3. ಮಕ್ಕಳನ್ನು ಮತ್ತು ಸಾಕುಪ್ರಾಣಿಗಳನ್ನು ಮನೆಯೊಳಗೆ ಸುರಕ್ಷಿತವಾಗಿ ಇರಿಸಿ.
4. ಸುರಕ್ಷಿತ ಅಂತರವನ್ನು ಕಾಯ್ದುಕೊಂಡು ಚಿರತೆಯನ್ನು ಗಮನಿಸಿ.

Don’ts
1. Do not run or panic when you see the leopard.
2. Do not try to chase, corner, or attack the leopard.
3. Do not gather in crowds near the leopard sighting area.
4. Do not feed the leopard or throw objects at it.

ಮಾಡಬಾರದವು
1. ಚಿರತೆಯನ್ನು ಕಂಡಾಗ ಓಡಬೇಡಿ ಅಥವಾ ಭಯಪಡಬೇಡಿ.
2. ಚಿರತೆಯನ್ನು ಓಡಿಸಲು, ಸುತ್ತುವರಿಸಲು ಅಥವಾ ದಾಳಿ ಮಾಡಲು ಪ್ರಯತ್ನಿಸಬೇಡಿ.
3. ಚಿರತೆ ಕಂಡ ಸ್ಥಳದ ಬಳಿ ಗುಂಪುಗೂಡಬೇಡಿ.
4. ಚಿರತೆಗೆ ಆಹಾರ ನೀಡಬೇಡಿ ಅಥವಾ ವಸ್ತುಗಳನ್ನು ಎಸೆಯಬೇಡಿ.
                    """.trimIndent()
                )
            }

            item {
                SafetyCard(
                    title = "🌿 Co-existence Tips",
                    subtitle = "ವನ್ಯಜೀವಿಗಳೊಂದಿಗೆ ಸುರಕ್ಷಿತ ಸಹಜೀವನ",
                    description = """
English
1. Protect forests and natural habitats to help wildlife live safely.
2. Avoid feeding or disturbing wild animals in their environment.
3. Keep surroundings clean and properly dispose of waste to prevent animal attraction.
4. Inform forest officials when wild animals are seen near villages or fields.

Kannada
1. ಕಾಡು ಮತ್ತು ನೈಸರ್ಗಿಕ ವಾಸಸ್ಥಳಗಳನ್ನು ಸಂರಕ್ಷಿಸಿ, ವನ್ಯಜೀವಿಗಳು ಸುರಕ್ಷಿತವಾಗಿ ಬದುಕಲು ಸಹಕರಿಸಿ.
2. ಕಾಡುಪ್ರಾಣಿಗಳಿಗೆ ಆಹಾರ ನೀಡುವುದು ಅಥವಾ ಅವುಗಳನ್ನು ಕಿರಿಕಿರಿ ಪಡಿಸುವುದನ್ನು ತಪ್ಪಿಸಿ.
3. ಪರಿಸರವನ್ನು ಸ್ವಚ್ಛವಾಗಿಟ್ಟುಕೊಂಡು, ಕಸದ ಸರಿಯಾದ ವಿಲೇವಾರಿ ಮಾಡಿ ಪ್ರಾಣಿಗಳನ್ನು ಆಕರ್ಷಿಸುವುದನ್ನು ತಪ್ಪಿಸಿ.
4. ಕಾಡುಪ್ರಾಣಿಗಳು ಗ್ರಾಮ ಅಥವಾ ಹೊಲಗಳ ಬಳಿ ಕಂಡುಬಂದರೆ ಅರಣ್ಯ ಅಧಿಕಾರಿಗಳಿಗೆ ಮಾಹಿತಿ ನೀಡಿ.
                    """.trimIndent()
                )
            }
        }
    }
}

@Composable
fun SafetyCard(
    title: String,
    subtitle: String,
    description: String
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(6.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {

            Text(
                text = title,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = subtitle,
                color = ForestGreen,
                fontWeight = FontWeight.Bold
            )

            Spacer(Modifier.height(8.dp))

            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}