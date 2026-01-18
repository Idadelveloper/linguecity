package com.example.linguecity.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.linguecity.R
import com.example.linguecity.database.MissionState
import com.example.linguecity.database.MissionWithChallenges
import com.example.linguecity.ui.MainViewModel
import com.example.linguecity.ui.components.BottomNavBar
import com.example.linguecity.ui.components.Screen
import com.example.linguecity.ui.theme.AppTheme
import com.example.linguecity.ui.theme.annotationFontFamily

@Composable
fun HomeScreen(modifier: Modifier = Modifier, mainViewModel: MainViewModel = viewModel()) {
    val navController = rememberNavController()
    val uiState by mainViewModel.uiState.collectAsState()
    val userName = uiState.currentUser?.name ?: "Agent"
    val walletBalance = uiState.currentUser?.walletBalance ?: 0

    Scaffold(
        modifier = modifier.fillMaxSize(),
        bottomBar = { BottomNavBar(navController = navController) }
    ) {
        NavHost(navController, startDestination = Screen.Home.route, Modifier.padding(it)) {
            composable(Screen.Home.route) { HomeContent(userName = userName, walletBalance = walletBalance, activeMission = uiState.activeMission, mainViewModel = mainViewModel) }
            composable(Screen.Missions.route) { MissionsScreen(mainViewModel = mainViewModel) }
            composable(Screen.Lessons.route) { LessonsScreen() }
            composable(Screen.Settings.route) { SettingsScreen() }
        }
    }
}

@Composable
fun HomeContent(modifier: Modifier = Modifier, userName: String, walletBalance: Int, activeMission: MissionWithChallenges?, mainViewModel: MainViewModel) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Header(userName = userName, walletBalance = walletBalance)
        Spacer(modifier = Modifier.height(16.dp))
        StreakAndLocationInfo()
        Spacer(modifier = Modifier.height(24.dp))
        if (activeMission != null) {
            ActiveMissionCard(activeMission = activeMission, mainViewModel = mainViewModel)
        } else {
            Button(onClick = { mainViewModel.generateNewMission() }) {
                Text("Generate Mission")
            }
        }
        Spacer(modifier = Modifier.height(24.dp))
        WordOfTheDayCard()
    }
}

@Composable
private fun Header(userName: String, walletBalance: Int) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Image(
                painter = painterResource(id = R.drawable.ic_profile),
                contentDescription = "Agent Profile Picture",
                modifier = Modifier
                    .size(40.dp)
                    .clip(CircleShape)
            )
            Spacer(modifier = Modifier.padding(horizontal = 8.dp))
            Column {
                Text(text = "ONLINE", fontSize = 12.sp, color = MaterialTheme.colorScheme.primary)
                Text(text = "Welcome, $userName", style = MaterialTheme.typography.bodyLarge)
            }
        }
         Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(8.dp))
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(painter = painterResource(id = R.drawable.coins), contentDescription = null, modifier = Modifier.size(20.dp), tint = Color.Unspecified)
                    Text("$walletBalance", color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.bodySmall)
                }
            }
            IconButton(onClick = { /*TODO*/ }) {
                Icon(Icons.Default.Notifications, contentDescription = "Notifications")
            }
        }
    }
}

@Composable
private fun StreakAndLocationInfo() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally)
    ) {
        InfoChip(text = "12 Days Streak", icon = painterResource(id = R.drawable.ic_streak))
        InfoChip(text = "Paris", icon = painterResource(id = R.drawable.ic_location))
        InfoChip(text = "French", icon = painterResource(id = R.drawable.ic_language))
    }
}

@Composable
private fun InfoChip(text: String, icon: androidx.compose.ui.graphics.painter.Painter) {
    Row(
        modifier = Modifier
            .background(MaterialTheme.colorScheme.surface.copy(alpha = 0.5f), RoundedCornerShape(8.dp))
            .border(1.dp, MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(8.dp))
            .padding(horizontal = 12.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(painter = icon, contentDescription = null, modifier = Modifier.size(16.dp), tint = MaterialTheme.colorScheme.primary)
        Spacer(modifier = Modifier.padding(horizontal = 4.dp))
        Text(text = text, style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
private fun ActiveMissionCard(activeMission: MissionWithChallenges, mainViewModel: MainViewModel) {
    val mission = activeMission.mission
    val challenges = activeMission.challenges
    val completedChallenges = challenges.count { it.state == com.example.linguecity.database.ChallengeState.COMPLETED }
    val progress = if (challenges.isNotEmpty()) completedChallenges.toFloat() / challenges.size.toFloat() else 0f

    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "Active Mission", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text(
                text = mission.state.name,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp)
        ) {
            Box {
                Image(
                    painter = painterResource(id = R.drawable.default_mission),
                    contentDescription = "Taxi Negotiation Mission",
                    modifier = Modifier.fillMaxWidth(),
                    contentScale = ContentScale.Crop
                )
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.8f), Color.Black),
                            )
                        )
                )
                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(16.dp)
                        .fillMaxWidth()
                ) {
                    Text(
                        text = mission.title,
                        style = MaterialTheme.typography.headlineMedium,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = mission.description,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(alpha = 0.8f)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text("$completedChallenges/${challenges.size} Tasks Complete", color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.bodySmall)
                        Text("${(progress * 100).toInt()}%", color = Color.White, style = MaterialTheme.typography.bodySmall)
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    LinearProgressIndicator(
                        progress = progress,
                        modifier = Modifier.fillMaxWidth(),
                        color = MaterialTheme.colorScheme.primary,
                        trackColor = Color.DarkGray
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    when (mission.state) {
                        MissionState.NOT_STARTED -> {
                            Button(onClick = { mainViewModel.updateMissionState(mission.missionId, MissionState.IN_PROGRESS) }, modifier = Modifier.fillMaxWidth()) {
                                Text("START")
                            }
                        }
                        MissionState.IN_PROGRESS -> {
                            OutlinedButton(
                                onClick = { /*TODO*/ },
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(8.dp),
                                colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.primary),
                                border = androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.primary)
                            ) {
                                Icon(Icons.Default.PlayArrow, contentDescription = "Resume Mission")
                                Text(text = "RESUME")
                            }
                        }
                        MissionState.COMPLETED -> {
                            Button(onClick = { /*TODO - navigate to review screen*/ }, modifier = Modifier.fillMaxWidth()) {
                                Text("GET FEEDBACK")
                            }
                        }
                        else -> {}
                    }
                }
            }
        }
    }
}

@Composable
private fun WordOfTheDayCard() {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(text = "Grok's Word of the Day", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(8.dp))
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f), RoundedCornerShape(16.dp)),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainer)
        ) {
            Box(modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 4.dp)) {
                Text(
                    text = "ID: #994-F",
                    modifier = Modifier.align(Alignment.TopEnd),
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.Gray.copy(alpha = 0.5f)
                )
                Column(modifier = Modifier.padding(8.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = "Flâneur", style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.padding(horizontal = 4.dp))
                        Text(text = "/flaˈnœʁ/", style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
                        Spacer(modifier = Modifier.padding(horizontal = 4.dp))
                        Box(modifier = Modifier.background(Color.DarkGray, RoundedCornerShape(4.dp)).padding(horizontal = 6.dp, vertical = 2.dp)) {
                            Text(text = "NOUN", style = MaterialTheme.typography.labelSmall)
                        }
                    }
                    Text(
                        text = "An idler or lounger.",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.primary,
                        fontWeight = FontWeight.Bold
                    )
                    HorizontalDivider(modifier = Modifier.padding(vertical = 16.dp), color = Color.DarkGray)
                    Text(
                        buildAnnotatedString {
                            append("\"STOP ACTING LIKE A ")
                            withStyle(style = SpanStyle(color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)) {
                                append("FLÂNEUR")
                            }
                            append(" AND GET TO THE EXTRACTION POINT BEFORE THE PATROLS SPOT YOU!\"")
                        },
                        style = MaterialTheme.typography.bodyLarge.copy(fontFamily = annotationFontFamily, lineHeight = 28.sp)
                    )
                    Text(
                        text = "- Grok",
                        modifier = Modifier.align(Alignment.End).padding(top = 4.dp),
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.Gray
                    )
                    TextButton(
                        onClick = { /*TODO*/ },
                        modifier = Modifier.align(Alignment.End)
                    ) {
                        Icon(painter = painterResource(id = R.drawable.ic_sound), contentDescription = "Play Pronunciation", modifier = Modifier.size(16.dp), tint = Color.Gray)
                        Spacer(modifier = Modifier.padding(horizontal = 4.dp))
                        Text(text = "Play Pronunciation", style = MaterialTheme.typography.labelMedium, color = Color.Gray)
                    }
                }
            }
        }
    }
}

@Composable
fun SettingsScreen() {
    Text(text = "Settings Screen")
}

@Preview(showBackground = true, uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES)
@Composable
fun HomeScreenPreview() {
    AppTheme {
        HomeScreen()
    }
}
