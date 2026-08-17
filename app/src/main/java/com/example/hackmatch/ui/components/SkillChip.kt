package com.example.hackmatch.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.hackmatch.theme.SkillColors

@Composable
fun SkillChip(
    skill: String,
    modifier: Modifier = Modifier,
    index: Int = 0
) {
    val color = SkillColors[index % SkillColors.size]
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .background(color.copy(alpha = 0.12f))
            .padding(horizontal = 12.dp, vertical = 6.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = skill,
            color = color.copy(alpha = 0.85f),
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold,
            style = MaterialTheme.typography.labelMedium
        )
    }
}

@Composable
fun SkillChipRow(
    skills: List<String>,
    modifier: Modifier = Modifier,
    maxDisplay: Int = 5
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        skills.take(maxDisplay).forEachIndexed { index, skill ->
            SkillChip(skill = skill, index = index)
        }
        if (skills.size > maxDisplay) {
            SkillChip(skill = "+${skills.size - maxDisplay}", index = maxDisplay)
        }
    }
}
