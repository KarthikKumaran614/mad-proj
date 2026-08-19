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
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = { /* Back */ }) {
                Icon(Icons.Rounded.ArrowBack, contentDescription = "Back")
            }
            Spacer(modifier = Modifier.weight(1f))
            Text(
                text = "Profile",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                color = HMOnSurface
            )
            Spacer(modifier = Modifier.weight(1f))
            Spacer(modifier = Modifier.width(48.dp)) // Offset for balance
        }

        Spacer(modifier = Modifier.height(24.dp))

        // Profile Picture with Camera Icon
        Box(
            modifier = Modifier.align(Alignment.CenterHorizontally)
        ) {
            Box(
                modifier = Modifier
                    .size(120.dp)
                    .clip(CircleShape)
                    .background(
                        Brush.linearGradient(listOf(avatarColor, avatarColor.copy(alpha = 0.5f)))
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = user.name.split(" ").map { it.first() }.joinToString(""),
                    color = Color.White,
                    fontSize = 40.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            
            // Camera icon
            FloatingActionButton(
                onClick = { /* Edit photo */ },
                containerColor = HMPink,
                contentColor = Color.White,
                shape = CircleShape,
                modifier = Modifier
                    .size(36.dp)
                    .align(Alignment.BottomEnd)
                    .offset(x = 4.dp, y = (-4).dp)
            ) {
                Icon(Icons.Rounded.PhotoCamera, contentDescription = "Edit photo", modifier = Modifier.size(18.dp))
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Fields (Minimalist Style)
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            ProfileField(label = "Name", value = user.name)
            ProfileField(label = "College", value = user.college)
            Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                Box(modifier = Modifier.weight(1f)) {
                    ProfileField(label = "Year", value = user.year)
                }
                Box(modifier = Modifier.weight(1f)) {
                    ProfileField(label = "LeetCode", value = user.leetcodeId.ifBlank { "Not set" })
                }
            }
            ProfileField(label = "Bio", value = user.bio, isLong = true)
            ProfileField(label = "Skills", value = user.skills.replace(",", ", "))
            ProfileField(label = "Email", value = user.email)
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Logout button
        Button(
            onClick = onLogout,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .height(56.dp),
            shape = RoundedCornerShape(28.dp),
            colors = ButtonDefaults.buttonColors(containerColor = HMPink)
        ) {
            Text("Log Out", fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(40.dp))
    }
}

@Composable
fun ProfileField(label: String, value: String, isLong: Boolean = false) {
    Column {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = HMPink,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(start = 12.dp, bottom = 4.dp)
        )
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = if (isLong) 80.dp else 56.dp),
            shape = RoundedCornerShape(28.dp),
            color = HMSurfaceLight
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 20.dp, vertical = if (isLong) 12.dp else 0.dp),
                contentAlignment = if (isLong) Alignment.TopStart else Alignment.CenterStart
            ) {
                Text(
                    text = value,
                    style = MaterialTheme.typography.bodyLarge,
                    color = HMOnSurface
                )
            }
        }
    }
}
