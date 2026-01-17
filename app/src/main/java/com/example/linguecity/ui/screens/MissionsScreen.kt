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
import com.example.linguecity.R
import com.example.linguecity.ui.components.ActiveChallengeCard
import com.example.linguecity.ui.components.CompletedChallengeCard
import com.example.linguecity.ui.components.LockedChallengeCard
import com.example.linguecity.ui.theme.AppTheme
import com.mapbox.geojson.Point
import com.mapbox.maps.CameraOptions
import com.mapbox.maps.Style
import com.mapbox.maps.extension.compose.MapboxMap
import com.mapbox.maps.extension.compose.animation.viewport.rememberMapViewportState
import com.mapbox.maps.extension.compose.style.MapStyle

@Composable
fun MissionsScreen(modifier: Modifier = Modifier) {
    var selectedTab by remember { mutableStateOf(1) }

    Column(modifier = modifier.fillMaxSize().padding(16.dp)) {
        Header()
        Spacer(modifier = Modifier.height(16.dp))
        SegmentedControl(selectedTab = selectedTab, onTabSelected = { selectedTab = it })
        Spacer(modifier = Modifier.height(16.dp))

        // Conditionally show Map View or Mission Log based on selected tab
        if (selectedTab == 0) {
            MapView(modifier = Modifier.weight(1f))
        } else {
            Column(modifier = Modifier.weight(1f)) {
                CurrentOperationCard()
                Spacer(modifier = Modifier.height(16.dp))
                MissionList(modifier = Modifier.weight(1f))
            }
            Spacer(modifier = Modifier.height(16.dp))
            ArchiveButton()
        }
    }
}

@Composable
private fun MapView(modifier: Modifier = Modifier) {
    // Paris coordinates: 48.8566° N, 2.3522° E
    val parisLocation = Point.fromLngLat(2.3522, 48.8566)

    val mapViewportState = rememberMapViewportState {
        setCameraOptions {
            center(parisLocation)
            zoom(15.5)
            pitch(60.0) // 3D perspective
            bearing(-17.6) // Rotate the map slightly
        }
    }

    Box(modifier = modifier.fillMaxSize()) {
        MapboxMap(
            modifier = Modifier.fillMaxSize(),
            mapViewportState = mapViewportState,
            style = {
                MapStyle(style = Style.STANDARD)
            }
        )
    }
}

@Composable
private fun Header() {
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
                    Text("250", color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.bodySmall)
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
private fun CurrentOperationCard() {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text("CURRENT OPERATION", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
        Text("THE PARISIAN NOMAD", style = MaterialTheme.typography.headlineLarge, fontWeight = FontWeight.Bold)
        Text("Goal: Navigate the city and secure survival essentials.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
        Spacer(modifier = Modifier.height(8.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("2/3 Challenges", color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.bodySmall)
            Text("66%", color = MaterialTheme.colorScheme.primary, style = MaterialTheme.typography.bodySmall)
        }
        LinearProgressIndicator(progress = { 0.66f }, modifier = Modifier.fillMaxWidth(), color = MaterialTheme.colorScheme.primary, trackColor = MaterialTheme.colorScheme.surfaceVariant)
    }
}

@Composable
private fun MissionList(modifier: Modifier = Modifier) {
    LazyColumn(modifier = modifier, verticalArrangement = Arrangement.spacedBy(16.dp)) {
        item {
            CompletedChallengeCard(
                title = "Le Petit Boulangerie",
                goal = "Negotiate a breakfast order",
                tasks = listOf(
                    ChallengeTask("Lesson: Greetings", true),
                    ChallengeTask("Lesson: Pastry Vocab", true)
                ),
                iconRes = R.drawable.ic_rocket
            )
        }
        item {
            ActiveChallengeCard(
                title = "Metro: Bastille",
                goal = "Purchase a multi-day transit pass",
                tasks = listOf(
                    ChallengeTask("Lesson: Directions", false),
                    ChallengeTask("Lesson: Numbers", false)
                ),
                reward = 200,
                iconRes = R.drawable.ic_rocket
            )
        }
        item {
            LockedChallengeCard(
                title = "L’Appel Uber",
                goal = "Successfully call a ride-share",
                reward = 250,
                prerequisite = "Lesson: Phone Calls",
                iconRes = R.drawable.ic_rocket
            )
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

data class ChallengeTask(val title: String, val isCompleted: Boolean)

@Preview(showBackground = true, uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES)
@Composable
fun MissionsScreenPreview() {
    AppTheme {
        MissionsScreen()
    }
}
