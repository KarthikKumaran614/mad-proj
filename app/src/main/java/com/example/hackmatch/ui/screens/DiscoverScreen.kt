package com.example.hackmatch.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hackmatch.data.model.User
import com.example.hackmatch.theme.*
import com.example.hackmatch.ui.components.AnimatedGradientBackground
import com.example.hackmatch.ui.components.SwipeCard

@Composable
fun DiscoverScreen(
    users: List<User>,
    onSwipeLeft: (User) -> Unit,
    onSwipeRight: (User) -> Unit,
    showMatchDialog: Boolean = false,
    matchedUserName: String = "",
    onDismissMatchDialog: () -> Unit = {}
) {
    AnimatedGradientBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp)
                .statusBarsPadding()
        ) {
            Spacer(modifier = Modifier.height(8.dp))
            // Header
            Text(
                text = "Discover",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                color = HMOnSurface
            )
            Text(
                text = "Find your hackathon teammates",
                style = MaterialTheme.typography.bodyMedium,
                color = HMOnSurfaceVariant
            )
            Spacer(modifier = Modifier.height(16.dp))

            if (users.isEmpty()) {
                // Empty state
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("🎯", fontSize = 64.sp)
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            "No more profiles",
                            style = MaterialTheme.typography.headlineMedium,
                            color = HMOnSurface,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "Check back later for new hackers!",
                            style = MaterialTheme.typography.bodyMedium,
                            color = HMOnSurfaceVariant,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            } else {
                // Card stack — show current user
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    // Show only the top card (first user in list)
                    val currentUser = users.first()
                    key(currentUser.id) {
                        SwipeCard(
                            user = currentUser,
                            onSwipeLeft = { onSwipeLeft(currentUser) },
                            onSwipeRight = { onSwipeRight(currentUser) },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
        }
    }

    // Match dialog
    if (showMatchDialog) {
        AlertDialog(
            onDismissRequest = onDismissMatchDialog,
            containerColor = HMSurface,
            title = {
                Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                    Text("🎉", fontSize = 48.sp)
                    Text(
                        "It's a Match!",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        color = HMGreen
                    )
                }
            },
            text = {
                Text(
                    "You and $matchedUserName both want to team up! Start chatting to plan your hackathon project.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = HMOnSurface,
                    textAlign = TextAlign.Center
                )
            },
            confirmButton = {
                Button(
                    onClick = onDismissMatchDialog,
                    colors = ButtonDefaults.buttonColors(containerColor = HMPurple)
                ) {
                    Text("Awesome!")
                }
            }
        )
    }
}
