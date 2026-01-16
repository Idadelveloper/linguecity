package com.example.linguecity.ui.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.ripple.rememberRipple
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.linguecity.R
import com.example.linguecity.ui.theme.AppTheme

@Composable
fun DefineProfileScreen(
    modifier: Modifier = Modifier, 
    onInitiateDeparture: (level: String, goal: String) -> Unit
) {
    var selectedLevel by remember { mutableStateOf<Level?>(null) }
    var selectedGoal by remember { mutableStateOf<Goal?>(null) }

    Scaffold(modifier = modifier.fillMaxSize()) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ProfileHeader()
            Spacer(modifier = Modifier.height(32.dp))
            LevelSelector(selectedLevel = selectedLevel, onLevelSelected = { selectedLevel = it })
            Spacer(modifier = Modifier.height(32.dp))
            GoalSelector(selectedGoal = selectedGoal, onGoalSelected = { selectedGoal = it })
            Spacer(modifier = Modifier.weight(1f))
            InitiateDepartureButton(
                onClick = { 
                    val currentLevel = selectedLevel
                    val currentGoal = selectedGoal
                    if (currentLevel != null && currentGoal != null) {
                        onInitiateDeparture(currentLevel.title, currentGoal.title)
                    }
                }, 
                enabled = selectedLevel != null && selectedGoal != null
            )
        }
    }
}

@Composable
private fun ProfileHeader() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(painter = painterResource(id = R.drawable.ic_language), contentDescription = null, tint = MaterialTheme.colorScheme.primary)
        Text(text = "LINGUECITY OS V2.0", style = MaterialTheme.typography.bodySmall)
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            buildAnnotatedString {
                append("DEFINE YOUR ")
                withStyle(style = SpanStyle(color = MaterialTheme.colorScheme.primary)) {
                    append("PROFILE")
                }
            },
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun LevelSelector(selectedLevel: Level?, onLevelSelected: (Level) -> Unit) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(text = "01. WHAT IS YOUR LEVEL?", style = MaterialTheme.typography.labelMedium, color = Color.Gray)
        Spacer(modifier = Modifier.height(16.dp))
        Level.values().forEach { level ->
            LevelOption(level = level, isSelected = selectedLevel == level, onSelected = { onLevelSelected(level) })
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
private fun GoalSelector(selectedGoal: Goal?, onGoalSelected: (Goal) -> Unit) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(text = "02. WHAT IS YOUR GOAL?", style = MaterialTheme.typography.labelMedium, color = Color.Gray)
        Spacer(modifier = Modifier.height(16.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
            Goal.values().forEach { goal ->
                GoalOption(goal = goal, isSelected = selectedGoal == goal, onSelected = { onGoalSelected(goal) })
            }
        }
    }
}

@Composable
private fun LevelOption(level: Level, isSelected: Boolean, onSelected: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .border(1.dp, if (isSelected) MaterialTheme.colorScheme.primary else Color.Gray, RoundedCornerShape(12.dp))
            .padding(16.dp)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = rememberRipple(),
                onClick = onSelected
            ),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(imageVector = level.icon, contentDescription = null, modifier = Modifier.size(24.dp))
        Spacer(modifier = Modifier.width(16.dp))
        Column {
            Text(text = level.title, fontWeight = FontWeight.Bold)
            Text(text = level.subtitle, style = MaterialTheme.typography.bodySmall, color = Color.Gray)
        }
        Spacer(modifier = Modifier.weight(1f))
        RadioButton(selected = isSelected, onClick = onSelected)
    }
}

@Composable
private fun GoalOption(goal: Goal, isSelected: Boolean, onSelected: () -> Unit) {
    val contentColor = if (isSelected) MaterialTheme.colorScheme.primary else Color.Gray
    Column(
        modifier = Modifier
            .border(1.dp, contentColor, RoundedCornerShape(12.dp))
            .padding(16.dp)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = rememberRipple(),
                onClick = onSelected
            ),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(imageVector = goal.icon, contentDescription = null, modifier = Modifier.size(24.dp), tint = contentColor)
        Spacer(modifier = Modifier.height(8.dp))
        Text(text = goal.title, color = contentColor)
    }
}

@Composable
private fun InitiateDepartureButton(onClick: () -> Unit, enabled: Boolean) {
    Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("SYS_READY", style = MaterialTheme.typography.bodySmall)
            Text(if (enabled) "100%" else "0%", style = MaterialTheme.typography.bodySmall)
        }
        LinearProgressIndicator(progress = if (enabled) 1f else 0f, modifier = Modifier.fillMaxWidth())
        Spacer(modifier = Modifier.height(8.dp))
        Button(
            onClick = onClick,
            enabled = enabled,
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
        ) {
            Text("INITIATE DEPARTURE")
            Spacer(modifier = Modifier.width(8.dp))
            Icon(painter = painterResource(id = R.drawable.ic_airplane), contentDescription = null)
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text("FLIGHT PATH SYNCHRONIZED", style = MaterialTheme.typography.bodySmall, color = Color.Gray)
    }
}

enum class Level(val title: String, val subtitle: String, val icon: ImageVector) {
    BEGINNER("BEGINNER", "Starting from zero", Icons.Default.Check),
    INTERMEDIATE("INTERMEDIATE", "Basic conversations", Icons.Default.KeyboardArrowRight),
    ADVANCED("ADVANCED", "Complex topics", Icons.Default.CheckCircle)
}

enum class Goal(val title: String, val icon: ImageVector) {
    SURVIVAL("SURVIVAL", Icons.Default.Check),
    FLUENCY("FLUENCY", Icons.Default.CheckCircle),
    BUSINESS("BUSINESS", Icons.Default.ArrowForward)
}

@Preview(showBackground = true, uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES)
@Composable
fun DefineProfileScreenPreview() {
    AppTheme {
        DefineProfileScreen(onInitiateDeparture = { _, _ -> })
    }
}
