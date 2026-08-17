package com.example.hackmatch.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Group
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hackmatch.data.model.Hackathon
import com.example.hackmatch.data.model.Team
import com.example.hackmatch.data.model.User
import com.example.hackmatch.theme.*

data class TeamWithDetails(
    val team: Team,
    val hackathon: Hackathon?,
    val members: List<User>
)

@Composable
fun MyTeamScreen(
    teams: List<TeamWithDetails>
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(HMBackground)
            .statusBarsPadding()
    ) {
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "My Teams",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold,
            color = HMOnSurface,
            modifier = Modifier.padding(horizontal = 20.dp)
        )
        Text(
            text = "${teams.size} active teams",
            style = MaterialTheme.typography.bodyMedium,
            color = HMOnSurfaceVariant,
            modifier = Modifier.padding(horizontal = 20.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (teams.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("🤝", fontSize = 64.sp)
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("No teams yet", style = MaterialTheme.typography.headlineMedium, color = HMOnSurface, fontWeight = FontWeight.Bold)
                    Text(
                        "Match with hackers and join\na hackathon to form a team!",
                        style = MaterialTheme.typography.bodyMedium,
                        color = HMOnSurfaceVariant,
                        textAlign = TextAlign.Center
                    )
                }
            }
        } else {
            LazyColumn(
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(teams) { teamDetails ->
                    TeamCard(teamDetails)
                }
            }
        }
    }
}

@Composable
private fun TeamCard(teamDetails: TeamWithDetails) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = HMSurfaceCard),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Rounded.Group, "Team", tint = HMPurple, modifier = Modifier.size(24.dp))
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Text(teamDetails.team.name, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = HMOnSurface)
                    if (teamDetails.hackathon != null) {
                        Text("for ${teamDetails.hackathon.name}", style = MaterialTheme.typography.bodySmall, color = HMCyan)
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            Text("Members", style = MaterialTheme.typography.labelMedium, color = HMOnSurfaceVariant)
            Spacer(modifier = Modifier.height(8.dp))
            teamDetails.members.forEach { member ->
                val avatarColor = Color(member.avatarColor.toLong() and 0xFFFFFFFF or (0xFF000000))
                Row(
                    modifier = Modifier.padding(vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Box(
                        modifier = Modifier.size(32.dp).clip(CircleShape)
                            .background(Brush.linearGradient(listOf(avatarColor, avatarColor.copy(alpha = 0.5f)))),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(member.name.split(" ").map { it.first() }.joinToString(""), color = Color.White, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }
                    Text(member.name, style = MaterialTheme.typography.bodyMedium, color = HMOnSurface)
                }
            }
        }
    }
}
