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
                .height(600.dp)
                .shadow(12.dp, RoundedCornerShape(28.dp)),
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(containerColor = HMSurfaceCard),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                // Large Avatar / Background
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                listOf(avatarColor.copy(alpha = 0.6f), avatarColor.copy(alpha = 0.9f))
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = user.name.split(" ").map { it.first() }.joinToString(""),
                        color = Color.White.copy(alpha = 0.2f),
                        fontSize = 120.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                
                // Bottom Gradient Overlay for text readability
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .fillMaxHeight(0.5f)
                        .align(Alignment.BottomCenter)
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.7f))
                            )
                        )
                )

                // Info Overlay (Bottom Left)
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(24.dp)
                        .fillMaxWidth(0.75f)
                ) {
                    Text(
                        text = "${user.name}, ${if (user.year.contains("st") || user.year.contains("nd") || user.year.contains("rd") || user.year.contains("th")) (18..22).random() else 21}", // Random age for demo
                        style = MaterialTheme.typography.headlineMedium,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "${user.college} · ${user.year} Year",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(alpha = 0.8f)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = user.bio,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.9f),
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    SkillChipRow(skills = user.skillList())
                }

                // Action Buttons (Floating Right)
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(bottom = 24.dp, end = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    // Like Button
                    FloatingActionButton(
                        onClick = onSwipeRight,
                        containerColor = HMPink,
                        contentColor = Color.White,
                        shape = CircleShape,
                        modifier = Modifier.size(50.dp)
                    ) {
                        Icon(Icons.Rounded.Favorite, contentDescription = "Like")
                    }
                    
                    // Star Button
                    FloatingActionButton(
                        onClick = { /* Super like */ },
                        containerColor = HMCyan,
                        contentColor = Color.White,
                        shape = CircleShape,
                        modifier = Modifier.size(44.dp)
                    ) {
                        Icon(Icons.Rounded.Star, contentDescription = "Star")
                    }
                    
                    // Dislike Button
                    FloatingActionButton(
                        onClick = onSwipeLeft,
                        containerColor = Color.White,
                        contentColor = HMRed,
                        shape = CircleShape,
                        modifier = Modifier.size(44.dp)
                    ) {
                        Icon(Icons.Rounded.Close, contentDescription = "Dislike")
                    }

                    // Info Button
                    FloatingActionButton(
                        onClick = { /* More info */ },
                        containerColor = Color.White.copy(alpha = 0.2f),
                        contentColor = Color.White,
                        shape = CircleShape,
                        modifier = Modifier.size(36.dp)
                    ) {
                        Text("i", fontWeight = FontWeight.Bold)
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
