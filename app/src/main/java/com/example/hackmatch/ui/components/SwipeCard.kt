package com.example.hackmatch.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.gestures.detectDragGestures
import com.example.hackmatch.data.model.User
import com.example.hackmatch.data.model.skillList
import com.example.hackmatch.theme.*
import kotlin.math.absoluteValue
import kotlin.math.roundToInt

@Composable
fun SwipeCard(
    user: User,
    modifier: Modifier = Modifier,
    onSwipeLeft: () -> Unit = {},
    onSwipeRight: () -> Unit = {},
) {
    var offsetX by remember { mutableFloatStateOf(0f) }
    var offsetY by remember { mutableFloatStateOf(0f) }
    var isDragging by remember { mutableStateOf(false) }

    val animatedOffsetX by animateFloatAsState(
        targetValue = if (isDragging) offsetX else 0f,
        animationSpec = spring(dampingRatio = 0.7f, stiffness = Spring.StiffnessLow),
        label = "offsetX"
    )
    val animatedOffsetY by animateFloatAsState(
        targetValue = if (isDragging) offsetY else 0f,
        animationSpec = spring(dampingRatio = 0.7f, stiffness = Spring.StiffnessLow),
        label = "offsetY"
    )

    val rotation = (animatedOffsetX / 40f).coerceIn(-15f, 15f)
    val likeAlpha = (animatedOffsetX / 300f).coerceIn(0f, 1f)
    val passAlpha = (-animatedOffsetX / 300f).coerceIn(0f, 1f)

    val avatarColor = Color(user.avatarColor.toLong() and 0xFFFFFFFF or (0xFF000000))

    Box(
        modifier = modifier
            .offset { IntOffset(animatedOffsetX.roundToInt(), animatedOffsetY.roundToInt()) }
            .graphicsLayer { rotationZ = rotation }
            .pointerInput(Unit) {
                detectDragGestures(
                    onDragStart = { isDragging = true },
                    onDragEnd = {
                        isDragging = false
                        when {
                            offsetX > 250f -> onSwipeRight()
                            offsetX < -250f -> onSwipeLeft()
                        }
                        offsetX = 0f
                        offsetY = 0f
                    },
                    onDragCancel = {
                        isDragging = false
                        offsetX = 0f
                        offsetY = 0f
                    },
                    onDrag = { change, dragAmount ->
                        change.consume()
                        offsetX += dragAmount.x
                        offsetY += dragAmount.y
                    }
                )
            }
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(520.dp)
                .shadow(12.dp, RoundedCornerShape(28.dp)),
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(containerColor = HMSurfaceCard),
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                // Background gradient with user's avatar color — warm soft version
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp)
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    avatarColor.copy(alpha = 0.25f),
                                    avatarColor.copy(alpha = 0.08f),
                                    Color.Transparent
                                )
                            )
                        )
                )

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    // Top section — Avatar and basic info
                    Column {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            // Avatar circle with initials
                            Box(
                                modifier = Modifier
                                    .size(72.dp)
                                    .clip(CircleShape)
                                    .background(
                                        Brush.linearGradient(
                                            colors = listOf(avatarColor, avatarColor.copy(alpha = 0.6f))
                                        )
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = user.name.split(" ").map { it.first() }.joinToString(""),
                                    color = Color.White,
                                    fontSize = 24.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Column {
                                Text(
                                    text = user.name,
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = HMOnSurface,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "${user.year} · ${user.college}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = HMOnSurfaceVariant
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(20.dp))

                        // Bio
                        Text(
                            text = user.bio,
                            style = MaterialTheme.typography.bodyLarge,
                            color = HMOnSurface.copy(alpha = 0.8f),
                            maxLines = 3,
                            overflow = TextOverflow.Ellipsis
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        // Skills
                        Text(
                            text = "SKILLS",
                            style = MaterialTheme.typography.labelSmall,
                            color = HMOnSurfaceVariant,
                            letterSpacing = 1.5.sp
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        SkillChipRow(skills = user.skillList())

                        Spacer(modifier = Modifier.height(16.dp))

                        // Looking for
                        if (user.lookingFor.isNotBlank()) {
                            Text(
                                text = "LOOKING FOR",
                                style = MaterialTheme.typography.labelSmall,
                                color = HMOnSurfaceVariant,
                                letterSpacing = 1.5.sp
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = user.lookingFor,
                                style = MaterialTheme.typography.bodyMedium,
                                color = HMOnSurface.copy(alpha = 0.6f),
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }

                    // Bottom action buttons
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Pass button
                        FilledIconButton(
                            onClick = onSwipeLeft,
                            modifier = Modifier.size(56.dp),
                            colors = IconButtonDefaults.filledIconButtonColors(
                                containerColor = HMRed.copy(alpha = 0.1f)
                            )
                        ) {
                            Icon(
                                Icons.Rounded.Close,
                                contentDescription = "Pass",
                                tint = HMRed,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                        // Super like button
                        FilledIconButton(
                            onClick = onSwipeRight,
                            modifier = Modifier.size(48.dp),
                            colors = IconButtonDefaults.filledIconButtonColors(
                                containerColor = HMCyan.copy(alpha = 0.1f)
                            )
                        ) {
                            Icon(
                                Icons.Rounded.Star,
                                contentDescription = "Super Like",
                                tint = HMCyan,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                        // Like button
                        FilledIconButton(
                            onClick = onSwipeRight,
                            modifier = Modifier.size(56.dp),
                            colors = IconButtonDefaults.filledIconButtonColors(
                                containerColor = HMGreen.copy(alpha = 0.1f)
                            )
                        ) {
                            Icon(
                                Icons.Rounded.Favorite,
                                contentDescription = "Like",
                                tint = HMGreen,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                    }
                }

                // LIKE overlay
                if (likeAlpha > 0.1f) {
                    Box(
                        modifier = Modifier
                            .padding(24.dp)
                            .align(Alignment.TopStart)
                            .rotate(-15f)
                            .clip(RoundedCornerShape(12.dp))
                            .background(HMGreen.copy(alpha = likeAlpha * 0.2f))
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        Text(
                            "MATCH!",
                            color = HMGreen.copy(alpha = likeAlpha),
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 28.sp
                        )
                    }
                }

                // PASS overlay
                if (passAlpha > 0.1f) {
                    Box(
                        modifier = Modifier
                            .padding(24.dp)
                            .align(Alignment.TopEnd)
                            .rotate(15f)
                            .clip(RoundedCornerShape(12.dp))
                            .background(HMRed.copy(alpha = passAlpha * 0.2f))
                            .padding(horizontal = 16.dp, vertical = 8.dp)
                    ) {
                        Text(
                            "PASS",
                            color = HMRed.copy(alpha = passAlpha),
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 28.sp
                        )
                    }
                }
            }
        }
    }
}
