package com.example.hackmatch.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hackmatch.theme.*

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun ProfileSetupScreen(
    onComplete: (bio: String, skills: String, year: String, lookingFor: String) -> Unit
) {
    var bio by remember { mutableStateOf("") }
    var selectedSkills by remember { mutableStateOf(setOf<String>()) }
    var year by remember { mutableStateOf("Junior") }
    var lookingFor by remember { mutableStateOf("") }
    var yearExpanded by remember { mutableStateOf(false) }

    val allSkills = listOf(
        "Kotlin", "Java", "Python", "JavaScript", "TypeScript", "React", "Node.js",
        "Swift", "Flutter", "Dart", "Go", "Rust", "C++", "C#",
        "Android", "iOS", "Web", "Backend", "DevOps", "Cloud",
        "ML/AI", "Data Science", "Blockchain", "Web3", "UI/UX",
        "Figma", "Firebase", "AWS", "Docker", "MongoDB", "SQL",
        "TensorFlow", "PyTorch", "Unity", "AR/VR", "Cybersecurity"
    )
    val years = listOf("Freshman", "Sophomore", "Junior", "Senior")

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.radialGradient(
                    colors = listOf(HMPurpleLight.copy(alpha = 0.3f), HMBackground),
                    center = Offset(400f, 200f),
                    radius = 1000f
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp)
                .statusBarsPadding()
        ) {
            Spacer(modifier = Modifier.height(24.dp))

            Text("Set up your profile", style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold, color = HMOnSurface)
            Text("Tell hackers what you bring to the table", style = MaterialTheme.typography.bodyMedium, color = HMOnSurfaceVariant)

            Spacer(modifier = Modifier.height(28.dp))

            // Year selector
            Text("Year", style = MaterialTheme.typography.labelLarge, color = HMOnSurface)
            Spacer(modifier = Modifier.height(8.dp))
            ExposedDropdownMenuBox(expanded = yearExpanded, onExpandedChange = { yearExpanded = it }) {
                OutlinedTextField(
                    value = year,
                    onValueChange = {},
                    readOnly = true,
                    modifier = Modifier.fillMaxWidth().menuAnchor(MenuAnchorType.PrimaryNotEditable),
                    shape = RoundedCornerShape(16.dp),
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = yearExpanded) },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = HMPurple, unfocusedBorderColor = HMOutline
                    )
                )
                ExposedDropdownMenu(expanded = yearExpanded, onDismissRequest = { yearExpanded = false }) {
                    years.forEach { y ->
                        DropdownMenuItem(text = { Text(y) }, onClick = { year = y; yearExpanded = false })
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Bio
            Text("Bio", style = MaterialTheme.typography.labelLarge, color = HMOnSurface)
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = bio,
                onValueChange = { if (it.length <= 200) bio = it },
                placeholder = { Text("Tell others about yourself...") },
                modifier = Modifier.fillMaxWidth().height(120.dp),
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = HMPurple, unfocusedBorderColor = HMOutline, cursorColor = HMPurple
                ),
                supportingText = { Text("${bio.length}/200", color = HMOnSurfaceVariant) }
            )

            Spacer(modifier = Modifier.height(20.dp))

            // Skills
            Text("Skills (tap to select)", style = MaterialTheme.typography.labelLarge, color = HMOnSurface)
            Spacer(modifier = Modifier.height(8.dp))
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                allSkills.forEach { skill ->
                    val isSelected = skill in selectedSkills
                    FilterChip(
                        selected = isSelected,
                        onClick = {
                            selectedSkills = if (isSelected) selectedSkills - skill else selectedSkills + skill
                        },
                        label = { Text(skill, fontSize = 12.sp) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = HMPurple.copy(alpha = 0.15f),
                            selectedLabelColor = HMPurpleDark,
                            containerColor = HMSurfaceLight,
                            labelColor = HMOnSurfaceVariant
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            borderColor = Color.Transparent,
                            selectedBorderColor = HMPurple,
                            enabled = true,
                            selected = isSelected
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Looking for
            Text("Looking for in teammates", style = MaterialTheme.typography.labelLarge, color = HMOnSurface)
            Spacer(modifier = Modifier.height(8.dp))
            OutlinedTextField(
                value = lookingFor,
                onValueChange = { if (it.length <= 150) lookingFor = it },
                placeholder = { Text("What kind of teammates are you looking for?") },
                modifier = Modifier.fillMaxWidth().height(100.dp),
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = HMPurple, unfocusedBorderColor = HMOutline, cursorColor = HMPurple
                )
            )

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = { onComplete(bio, selectedSkills.joinToString(","), year, lookingFor) },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = HMPurple),
                enabled = bio.isNotBlank() && selectedSkills.isNotEmpty()
            ) {
                Text("Start Matching ⚡", fontSize = 16.sp, fontWeight = FontWeight.SemiBold)
            }

            Spacer(modifier = Modifier.height(32.dp))
        }
    }
}
