package com.example.hackmatch.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hackmatch.data.model.Hackathon
import com.example.hackmatch.data.model.tagList
import com.example.hackmatch.theme.*
import com.example.hackmatch.ui.components.SkillChipRow

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun HackathonDetailScreen(
    hackathon: Hackathon,
    onBack: () -> Unit,
    onJoin: () -> Unit
) {
    val accentColor = Color(hackathon.accentColor)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(HMBackground)
    ) {
        // Header with gradient
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(200.dp)
                .background(
                    Brush.verticalGradient(
                        colors = listOf(accentColor.copy(alpha = 0.35f), accentColor.copy(alpha = 0.08f), Color.Transparent)
                    )
                )
        ) {
            TopAppBar(
                title = {},
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Rounded.ArrowBack, "Back", tint = HMOnSurface)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
            )
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .padding(horizontal = 24.dp, vertical = 16.dp)
            ) {
                if (hackathon.isOnline) {
                    Surface(shape = RoundedCornerShape(12.dp), color = HMGreen.copy(alpha = 0.12f)) {
                        Text("🌐 Online", modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp), color = HMGreen, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                }
                Text(hackathon.name, style = MaterialTheme.typography.displayMedium, fontWeight = FontWeight.ExtraBold, color = HMOnSurface)
                Text(hackathon.tagline, style = MaterialTheme.typography.bodyLarge, color = HMOnSurface.copy(alpha = 0.7f))
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp)
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // Quick info cards
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                InfoCard(icon = "📅", label = "Date", value = hackathon.date, modifier = Modifier.weight(1f))
                InfoCard(icon = "👥", label = "Team Size", value = "Up to ${hackathon.teamSize}", modifier = Modifier.weight(1f))
            }

            Spacer(modifier = Modifier.height(12.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                InfoCard(icon = "🏆", label = "Prizes", value = hackathon.prizes, modifier = Modifier.weight(1f))
                InfoCard(icon = "🏛️", label = "Organizer", value = hackathon.organizer, modifier = Modifier.weight(1f))
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Description
            Text("About", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = HMOnSurface)
            Spacer(modifier = Modifier.height(8.dp))
            Text(hackathon.description, style = MaterialTheme.typography.bodyLarge, color = HMOnSurface.copy(alpha = 0.75f), lineHeight = 24.sp)

            Spacer(modifier = Modifier.height(20.dp))

            // Venue
            Text("📍 Venue", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold, color = HMOnSurface)
            Spacer(modifier = Modifier.height(4.dp))
            Text(hackathon.venue, style = MaterialTheme.typography.bodyMedium, color = HMOnSurfaceVariant)

            Spacer(modifier = Modifier.height(20.dp))

            // Tags
            Text("Tracks", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold, color = HMOnSurface)
            Spacer(modifier = Modifier.height(8.dp))
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                hackathon.tagList().forEachIndexed { i, tag ->
                    com.example.hackmatch.ui.components.SkillChip(skill = tag, index = i)
                }
            }

            if (hackathon.registrationDeadline.isNotBlank()) {
                Spacer(modifier = Modifier.height(16.dp))
                Text("⏰ Registration deadline: ${hackathon.registrationDeadline}", style = MaterialTheme.typography.bodyMedium, color = HMOrange)
            }

            Spacer(modifier = Modifier.height(32.dp))

            val uriHandler = LocalUriHandler.current

            if (hackathon.registrationUrl.isNotBlank()) {
                Button(
                    onClick = { uriHandler.openUri(hackathon.registrationUrl) },
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = HMRedGradientStart)
                ) {
                    Text("Apply to ${hackathon.name}", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color.White)
                }
                Spacer(modifier = Modifier.height(16.dp))
            }

            // Join button
            OutlinedButton(
                onClick = onJoin,
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(16.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, accentColor)
            ) {
                Text("Find Teammates", fontSize = 15.sp, fontWeight = FontWeight.SemiBold, color = accentColor)
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}

@Composable
private fun InfoCard(icon: String, label: String, value: String, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = HMSurfaceCard),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Column(modifier = Modifier.padding(14.dp)) {
            Text(icon, fontSize = 20.sp)
            Spacer(modifier = Modifier.height(6.dp))
            Text(label, style = MaterialTheme.typography.labelSmall, color = HMOnSurfaceVariant)
            Text(value, style = MaterialTheme.typography.bodySmall, color = HMOnSurface, fontWeight = FontWeight.SemiBold)
        }
    }
}
