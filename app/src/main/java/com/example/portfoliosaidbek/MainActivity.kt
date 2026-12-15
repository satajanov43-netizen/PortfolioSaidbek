
package com.example.portfolio

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF10121B)
private val CardColor = Color(0xFF1C2030)
private val Purple = Color(0xFF9875FF)
private val White = Color(0xFFFFFFFF)
private val Gray = Color(0xFFB0B3C0)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                PortfolioApp()
            }
        }
    }
}

@Composable
fun PortfolioApp() {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Background
    ) {
        Column(
            modifier = Modifier
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(30.dp))

            // Profile
            Box(
                modifier = Modifier
                    .size(110.dp)
                    .background(Purple, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "JD",
                    fontSize = 38.sp,
                    fontWeight = FontWeight.Bold,
                    color = White
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            Text(
                text = "John Developer",
                color = White,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Android Developer",
                color = Purple,
                fontSize = 17.sp
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = "I create beautiful and modern Android applications.",
                color = Gray,
                fontSize = 14.sp,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(30.dp))

            // About
            SectionTitle("About Me")

            InfoCard {
                Text(
                    text = "Hello! I'm an Android developer passionate " +
                            "about creating mobile applications using " +
                            "Kotlin and Jetpack Compose.",
                    color = Gray,
                    fontSize = 15.sp
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Skills
            SectionTitle("My Skills")

            InfoCard {
                val skills = listOf(
                    "Kotlin",
                    "Jetpack Compose",
                    "Android Studio",
                    "Firebase",
                    "Git & GitHub"
                )

                skills.forEach { skill ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 7.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("●", color = Purple)
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(skill, color = White, fontSize = 15.sp)
                    }
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Projects
            SectionTitle("My Projects")

            ProjectCard(
                title = "Weather App",
                description = "Weather application built with Kotlin."
            )

            ProjectCard(
                title = "Notes App",
                description = "Simple and beautiful notes application."
            )

            ProjectCard(
                title = "Shopping App",
                description = "Modern online shopping application."
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Contact
            SectionTitle("Contact Me")

            InfoCard {
                Text(
                    text = "Let's work together!",
                    color = White,
                    fontSize = 19.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text("Email: example@gmail.com", color = Gray)
                Text("Telegram: @yourusername", color = Gray)
                Text("GitHub: github.com/username", color = Gray)
            }

            Spacer(modifier = Modifier.height(25.dp))

            Text(
                text = "© 2026 John Developer",
                color = Gray,
                fontSize = 12.sp
            )

            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}

@Composable
fun SectionTitle(title: String) {
    Text(
        text = title,
        color = White,
        fontSize = 22.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp)
    )
}

@Composable
fun InfoCard(content: @Composable ColumnScope.() -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = CardColor
        )
    ) {
        Column(
            modifier = Modifier.padding(18.dp),
            content = content
        )
    }
}

@Composable
fun ProjectCard(
    title: String,
    description: String
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = 12.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = CardColor
        )
    ) {
        Column(
            modifier = Modifier.padding(18.dp)
        ) {
            Text(
                text = title,
                color = Purple,
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = description,
                color = Gray,
                fontSize = 14.sp
            )
        }
    }
}
