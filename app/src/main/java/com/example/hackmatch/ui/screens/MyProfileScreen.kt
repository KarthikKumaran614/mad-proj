package com.example.hackmatch.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hackmatch.data.model.User
import com.example.hackmatch.data.model.skillList
import com.example.hackmatch.theme.*
import com.example.hackmatch.ui.components.SkillChipRow

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MyProfileScreen(
    user: User,
    onLogout: () -> Unit
) {
    val avatarColor = Color(user.avatarColor.toLong() and 0xFFFFFFFF or (0xFF000000))

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(HMBackground)
            .verticalScroll(rememberScrollState())
            .statusBarsPadding()
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        // Header
        Text(
            text = "My Profile",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold,
            color = HMOnSurface,
            modifier = Modifier.padding(horizontal = 20.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Profile card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = HMSurfaceCard),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Avatar
                Box(
                    modifier = Modifier
                        .size(96.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.linearGradient(listOf(avatarColor, avatarColor.copy(alpha = 0.5f)))
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = user.name.split(" ").map { it.first() }.joinToString(""),
                        color = Color.White,
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(user.name, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = HMOnSurface)
                Text("${user.year} · ${user.college}", style = MaterialTheme.typography.bodyMedium, color = HMOnSurfaceVariant)

                Spacer(modifier = Modifier.height(12.dp))

                Text(user.bio, style = MaterialTheme.typography.bodyMedium, color = HMOnSurface.copy(alpha = 0.75f))
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Skills section
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = HMSurfaceCard),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Rounded.Code, "Skills", tint = HMPurple, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Skills", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold, color = HMOnSurface)
                }
                Spacer(modifier = Modifier.height(12.dp))
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    user.skillList().forEachIndexed { i, skill ->
                        com.example.hackmatch.ui.components.SkillChip(skill = skill, index = i)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Looking for section
        if (user.lookingFor.isNotBlank()) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp),
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = HMSurfaceCard),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.Search, "Looking for", tint = HMCyan, modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Looking For", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold, color = HMOnSurface)
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(user.lookingFor, style = MaterialTheme.typography.bodyMedium, color = HMOnSurface.copy(alpha = 0.75f))
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Contact info
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = HMSurfaceCard),
            elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Rounded.Link, "Links", tint = HMGreen, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Links", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold, color = HMOnSurface)
                }
                Spacer(modifier = Modifier.height(12.dp))
                if (user.github.isNotBlank()) {
                    Text("🔗 ${user.github}", style = MaterialTheme.typography.bodyMedium, color = HMOnSurfaceVariant)
                    Spacer(modifier = Modifier.height(4.dp))
                }
                if (user.linkedin.isNotBlank()) {
                    Text("💼 ${user.linkedin}", style = MaterialTheme.typography.bodyMedium, color = HMOnSurfaceVariant)
                }
                Text("📧 ${user.email}", style = MaterialTheme.typography.bodyMedium, color = HMOnSurfaceVariant)
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Logout button
        OutlinedButton(
            onClick = onLogout,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .height(50.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = HMRed),
            border = ButtonDefaults.outlinedButtonBorder(enabled = true).copy(brush = Brush.horizontalGradient(listOf(HMRed.copy(alpha = 0.5f), HMRed.copy(alpha = 0.5f))))
        ) {
            Icon(Icons.Rounded.Logout, "Logout", modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text("Log Out", fontWeight = FontWeight.SemiBold)
        }

        Spacer(modifier = Modifier.height(40.dp))
    }
}
