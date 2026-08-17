package com.example.hackmatch.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hackmatch.data.model.Hackathon
import com.example.hackmatch.theme.*

// Curated pastel bubble palette — richer than the reference, matching HackMatch's warm vibe
private val BubbleColors = listOf(
    Color(0xFF9B7BF7),  // Soft violet
    Color(0xFFF4A261),  // Warm amber
    Color(0xFF5DADE2),  // Sky blue
    Color(0xFFE85D8C),  // Rose pink
    Color(0xFF6BBF7A),  // Sage green
    Color(0xFFE8946A),  // Peach terracotta
    Color(0xFF5DC8E8),  // Aqua
    Color(0xFFD4785A),  // Deep terracotta
)

// Corresponding soft pastel tints for the row backgrounds
private val BubbleTints = listOf(
    Color(0xFFF0EBFF),  // Lavender tint
    Color(0xFFFFF3E0),  // Warm amber tint
    Color(0xFFE8F4FD),  // Sky blue tint
    Color(0xFFFDE8EF),  // Rose pink tint
    Color(0xFFE8F5E9),  // Sage green tint
    Color(0xFFFFF0E8),  // Peach tint
    Color(0xFFE0F7FA),  // Aqua tint
    Color(0xFFFBE9E7),  // Deep terracotta tint
)

@Composable
fun HackathonsScreen(
    hackathons: List<Hackathon>,
    onHackathonClick: (Hackathon) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(HMBackground)
            .statusBarsPadding()
    ) {
        Spacer(modifier = Modifier.height(20.dp))

        // Header — bold title like reference
        Text(
            text = "Hackathons",
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.ExtraBold,
            color = HMOnSurface,
            modifier = Modifier.padding(horizontal = 24.dp)
        )
        Spacer(modifier = Modifier.height(4.dp))

        // Subtitle row with "See all"
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Upcoming Events",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = HMOnSurface
            )
            Text(
                text = "${hackathons.size} events",
                style = MaterialTheme.typography.bodySmall,
                color = HMOnSurfaceVariant
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Bubble list
        LazyColumn(
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 4.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            itemsIndexed(hackathons) { index, hackathon ->
                BubbleHackathonRow(
                    hackathon = hackathon,
                    index = index,
                    onClick = { onHackathonClick(hackathon) }
                )
            }
            // Bottom spacer for navbar clearance
            item { Spacer(modifier = Modifier.height(8.dp)) }
        }
    }
}

@Composable
private fun BubbleHackathonRow(
    hackathon: Hackathon,
    index: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val bubbleColor = BubbleColors[index % BubbleColors.size]
    val tintColor = BubbleTints[index % BubbleTints.size]

    // Entrance animation
    val animatedScale = remember { Animatable(0.92f) }
    LaunchedEffect(Unit) {
        animatedScale.animateTo(
            targetValue = 1f,
            animationSpec = spring(
                dampingRatio = Spring.DampingRatioMediumBouncy,
                stiffness = Spring.StiffnessLow
            )
        )
    }

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .scale(animatedScale.value)
            .shadow(
                elevation = 4.dp,
                shape = RoundedCornerShape(24.dp),
                ambientColor = bubbleColor.copy(alpha = 0.15f),
                spotColor = bubbleColor.copy(alpha = 0.1f)
            )
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick
            ),
        shape = RoundedCornerShape(24.dp),
        color = tintColor
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Numbered bubble circle
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(bubbleColor),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "${index + 1}",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
            }

            // Hackathon name & tagline
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                Text(
                    text = hackathon.name,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = HMOnSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = hackathon.date,
                    style = MaterialTheme.typography.bodySmall,
                    color = HMOnSurfaceVariant,
                    maxLines = 1
                )
            }

            // Team size badge — right aligned like the score in the reference
            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "👥 ${hackathon.teamSize}",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = HMOnSurface,
                )
                if (hackathon.isOnline) {
                    Spacer(modifier = Modifier.height(2.dp))
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(8.dp))
                            .background(HMGreen.copy(alpha = 0.15f))
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = "Online",
                            fontSize = 10.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = HMGreen
                        )
                    }
                }
            }
        }
    }
}
