package com.example.hackmatch.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hackmatch.data.model.Hackathon
import com.example.hackmatch.data.model.tagList
import com.example.hackmatch.theme.*

@Composable
fun HackathonCard(
    hackathon: Hackathon,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val accentColor = Color(hackathon.accentColor)

    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = HMSurfaceCard),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Box {
            // Accent gradient top strip
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(4.dp)
                    .background(
                        Brush.horizontalGradient(
                            colors = listOf(accentColor, accentColor.copy(alpha = 0.3f))
                        )
                    )
            )

            Column(modifier = Modifier.padding(20.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Hackathon icon circle
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .background(accentColor.copy(alpha = 0.12f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = hackathon.name.take(2).uppercase(),
                            color = accentColor,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        )
                    }

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = hackathon.name,
                            style = MaterialTheme.typography.titleLarge,
                            color = HMOnSurface,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = hackathon.tagline,
                            style = MaterialTheme.typography.bodySmall,
                            color = HMOnSurfaceVariant,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    if (hackathon.isOnline) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = HMGreen.copy(alpha = 0.1f)
                        ) {
                            Text(
                                "Online",
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                color = HMGreen,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    InfoPill(label = "📅", value = hackathon.date)
                    InfoPill(label = "👥", value = "Team of ${hackathon.teamSize}")
                }

                Spacer(modifier = Modifier.height(10.dp))

                Text(
                    text = hackathon.prizes,
                    style = MaterialTheme.typography.labelLarge,
                    color = HMCyan,
                    fontWeight = FontWeight.SemiBold
                )

                Spacer(modifier = Modifier.height(10.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    hackathon.tagList().take(4).forEachIndexed { i, tag ->
                        SkillChip(skill = tag, index = i)
                    }
                }
            }
        }
    }
}

@Composable
private fun InfoPill(label: String, value: String) {
    Text(
        text = "$label $value",
        style = MaterialTheme.typography.bodySmall,
        color = HMOnSurfaceVariant
    )
}
