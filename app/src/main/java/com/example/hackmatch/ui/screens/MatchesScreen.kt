package com.example.hackmatch.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hackmatch.data.model.User
import com.example.hackmatch.theme.*
import com.example.hackmatch.ui.components.MatchItem

@Composable
fun MatchesScreen(
    matches: List<Pair<Long, User>>,  // matchId to matched User
    lastMessages: Map<Long, String>,   // matchId to last message
    onMatchClick: (matchId: Long, user: User) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(HMBackground)
            .statusBarsPadding()
    ) {
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Matches",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold,
            color = HMOnSurface,
            modifier = Modifier.padding(horizontal = 20.dp)
        )
        Text(
            text = "${matches.size} teammates found",
            style = MaterialTheme.typography.bodyMedium,
            color = HMOnSurfaceVariant,
            modifier = Modifier.padding(horizontal = 20.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (matches.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("💬", fontSize = 64.sp)
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("No matches yet", style = MaterialTheme.typography.headlineMedium, color = HMOnSurface, fontWeight = FontWeight.Bold)
                    Text("Keep swiping to find teammates!", style = MaterialTheme.typography.bodyMedium, color = HMOnSurfaceVariant, textAlign = TextAlign.Center)
                }
            }
        } else {
            LazyColumn {
                items(matches) { (matchId, user) ->
                    MatchItem(
                        user = user,
                        lastMessage = lastMessages[matchId] ?: "",
                        onClick = { onMatchClick(matchId, user) }
                    )
                    HorizontalDivider(color = HMOutline.copy(alpha = 0.5f), modifier = Modifier.padding(horizontal = 20.dp))
                }
            }
        }
    }
}
