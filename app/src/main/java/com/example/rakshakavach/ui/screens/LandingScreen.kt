package com.example.rakshakavach.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.rakshakavach.ui.components.LargeSafetyButton
import com.example.rakshakavach.ui.components.SafetyLogo
import com.example.rakshakavach.ui.theme.CoalGray
import com.example.rakshakavach.ui.theme.HazardBlack
import com.example.rakshakavach.ui.theme.SafetyAmber
import com.example.rakshakavach.ui.theme.SafetyYellow

@Composable
fun LandingScreen(
    onLogin: () -> Unit,
    onRegister: () -> Unit,
    onGuest: () -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(390.dp)
                    .clip(RoundedCornerShape(bottomStart = 28.dp, bottomEnd = 28.dp))
                    .background(Brush.verticalGradient(listOf(HazardBlack, CoalGray)))
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val stripeWidth = size.width / 8f
                    for (i in -2..10) {
                        drawLine(
                            color = SafetyYellow.copy(alpha = 0.14f),
                            start = Offset(i * stripeWidth, size.height),
                            end = Offset((i + 2) * stripeWidth, 0f),
                            strokeWidth = stripeWidth * 0.55f
                        )
                    }
                }
                Column(
                    modifier = Modifier
                        .align(Alignment.Center)
                        .padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    SafetyLogo()
                    Spacer(Modifier.height(22.dp))
                    Text(
                        text = "Raksha-Kavach",
                        color = SafetyYellow,
                        style = MaterialTheme.typography.displaySmall,
                        fontWeight = FontWeight.ExtraBold
                    )
                    Text(
                        text = "Your Daily Safety Shield",
                        color = MaterialTheme.colorScheme.surface,
                        style = MaterialTheme.typography.titleMedium
                    )
                    Spacer(Modifier.height(22.dp))
                    Card(
                        shape = RoundedCornerShape(8.dp),
                        colors = CardDefaults.cardColors(containerColor = SafetyYellow),
                        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
                    ) {
                        Text(
                            text = "Select a task, verify PPE, check risk, log near misses, and learn one safety habit every day.",
                            modifier = Modifier.padding(16.dp),
                            color = HazardBlack,
                            style = MaterialTheme.typography.bodyLarge,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        }
        item {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 22.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    LargeSafetyButton(
                        text = "Login",
                        onClick = onLogin,
                        icon = Icons.Default.Person,
                        modifier = Modifier.weight(1f)
                    )
                    LargeSafetyButton(
                        text = "Register",
                        onClick = onRegister,
                        icon = Icons.Default.CheckCircle,
                        modifier = Modifier.weight(1f),
                        filled = false
                    )
                }
                OutlinedButton(
                    onClick = onGuest,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    androidx.compose.material3.Icon(Icons.Default.PlayArrow, contentDescription = null)
                    Spacer(Modifier.width(8.dp))
                    Text("Continue as Guest", style = MaterialTheme.typography.labelLarge)
                }
                Text(
                    text = "Offline-first safety records stay on this device.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
        item { Spacer(Modifier.height(24.dp)) }
    }
}
