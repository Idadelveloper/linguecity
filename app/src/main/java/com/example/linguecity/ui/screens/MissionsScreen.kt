package com.example.linguecity.ui.screens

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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.linguecity.R
import com.example.linguecity.database.ChallengeEntity
import com.example.linguecity.database.ChallengeState
import com.example.linguecity.ui.MainViewModel
import com.example.linguecity.ui.components.ActiveChallengeCard
import com.example.linguecity.ui.components.CompletedChallengeCard
import com.example.linguecity.ui.components.LockedChallengeCard
import com.example.linguecity.ui.theme.AppTheme

@Composable
fun MissionsScreen(modifier: Modifier = Modifier, mainViewModel: MainViewModel = viewModel()) {
    val uiState by mainViewModel.uiState.collectAsState()
    val activeMission = uiState.activeMission
    val walletBalance = uiState.currentUser?.walletBalance ?: 0
    var selectedTab by remember { mutableStateOf(1) }

    Column(modifier = modifier.fillMaxSize().padding(16.dp)) {
        Header(walletBalance = walletBalance)
        Spacer(modifier = Modifier.height(16.dp))
        SegmentedControl(selectedTab = selectedTab, onTabSelected = { selectedTab = it })
        Spacer(modifier = Modifier.height(16.dp))
        if (activeMission != null) {
            CurrentOperationCard(activeMission = activeMission)
            Spacer(modifier = Modifier.height(16.dp))
            MissionList(challenges = activeMission.challenges, modifier = Modifier.weight(1f))
        } else {
            Text("No active missions.")
        }
        Spacer(modifier = Modifier.height(16.dp))
        ArchiveButton()
    }
}

@Composable
private fun Header(walletBalance: Int) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text("MISSION LOG", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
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
private fun SegmentedControl(selectedTab: Int, onTabSelected: (Int) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Button(
            onClick = { onTabSelected(0) },
            modifier = Modifier
                .weight(1f)
                .height(48.dp),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = if (selectedTab == 0) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant,
                contentColor = if (selectedTab == 0) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant
            ),
            border = if (selectedTab == 0) androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.primary) else null
        ) {
            Text("Map View")
        }
        Button(
            onClick = { onTabSelected(1) },
            modifier = Modifier
                .weight(1f)
                .height(48.dp),
            shape = RoundedCornerShape(8.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = if (selectedTab == 1) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceVariant,
                contentColor = if (selectedTab == 1) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant
            ),
            border = if (selectedTab == 1) androidx.compose.foundation.BorderStroke(1.dp, MaterialTheme.colorScheme.primary) else null
        ) {
            Text("Mission Log")
        }
    }
}

@Composable
private fun CurrentOperationCard(activeMission: com.example.linguecity.database.MissionWithChallenges) {
    val mission = activeMission.mission
    val challenges = activeMission.challenges
    val completedChallenges = challenges.count { it.state == ChallengeState.COMPLETED }
    val progress = if (challenges.isNotEmpty()) completedChallenges.toFloat() / challenges.size.toFloat() else 0f

    Column(modifier = Modifier.fillMaxWidth()) {
        Text("CURRENT OPERATION", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
        Text(mission.title, style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold)
        Text(mission.description, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
        Spacer(modifier = Modifier.height(8.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("$completedChallenges/${challenges.size} Challenges", color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.bodySmall)
            Text("${(progress * 100).toInt()}%", color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.bodySmall)
        }
        LinearProgressIndicator(progress = { progress }, modifier = Modifier.fillMaxWidth(), color = MaterialTheme.colorScheme.primary, trackColor = MaterialTheme.colorScheme.surfaceVariant)
    }
}

@Composable
private fun MissionList(modifier: Modifier = Modifier, challenges: List<ChallengeEntity>) {
    LazyColumn(modifier = modifier, verticalArrangement = Arrangement.spacedBy(16.dp)) {
        items(challenges) { challenge ->
            when (challenge.state) {
                ChallengeState.LOCKED -> LockedChallengeCard(
                    title = challenge.title,
                    goal = challenge.goal,
                    reward = challenge.maxReward,
                    prerequisite = "Lesson Required", // This should be dynamic in a real app
                    iconRes = R.drawable.ic_rocket
                )
                ChallengeState.ACTIVE -> ActiveChallengeCard(
                    title = challenge.title,
                    goal = challenge.goal,
                    tasks = emptyList(), // This would be fetched from the DB
                    reward = challenge.maxReward,
                    iconRes = R.drawable.ic_rocket
                )
                ChallengeState.COMPLETED -> CompletedChallengeCard(
                    title = challenge.title,
                    goal = challenge.goal,
                    tasks = emptyList(), // This would be fetched from the DB
                    iconRes = R.drawable.ic_rocket
                )
            }
        }
    }
}

@Composable
private fun ArchiveButton() {
    Button(onClick = { /*TODO*/ }, modifier = Modifier.fillMaxWidth(), colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
        Icon(painter = painterResource(id = R.drawable.ic_folder), contentDescription = null)
        Text("VIEW MISSION ARCHIVE", color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Preview(showBackground = true, uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES)
@Composable
fun MissionsScreenPreview() {
    AppTheme {
        MissionsScreen()
    }
}
