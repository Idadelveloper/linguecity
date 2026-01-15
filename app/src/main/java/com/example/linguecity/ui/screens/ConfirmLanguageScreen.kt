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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.linguecity.ui.theme.AppTheme

data class LanguageInfo(val language: String, val variant: String? = null, val designationCode: String)

private val cityLanguageMap = mapOf(
    "Madrid" to LanguageInfo("Spanish", "CASTELLANO", "MAD-ESP-01"),
    "Paris" to LanguageInfo("French", null, "PAR-FRA-01"),
    "Yaoundé" to LanguageInfo("French", null, "YAO-FRA-01")
)

@Composable
fun ConfirmLanguageScreen(
    cityName: String,
    onInitialize: () -> Unit,
    onChangeCity: () -> Unit,
    modifier: Modifier = Modifier
) {
    val languageInfo = cityLanguageMap[cityName] ?: LanguageInfo("Unknown", null, "XXX-XXX-00")

    Scaffold(modifier = modifier.fillMaxSize()) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ConfirmationHeader()
            Spacer(modifier = Modifier.height(32.dp))
            DetailsCard(cityName = cityName, languageInfo = languageInfo)
            Spacer(modifier = Modifier.weight(1f))
            InitializeButton(onClick = onInitialize)
            ChangeCityButton(onClick = onChangeCity)
        }
    }
}

@Composable
private fun ConfirmationHeader() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.CheckCircle, contentDescription = "Confirmation", tint = MaterialTheme.colorScheme.primary)
            Text("CONFIRMATION", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
        }
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            buildAnnotatedString {
                append("TARGET LANGUAGE ")
                withStyle(style = SpanStyle(color = Color.Gray)) {
                    append("ACQUIRED")
                }
            },
            style = MaterialTheme.typography.headlineLarge,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun DetailsCard(cityName: String, languageInfo: LanguageInfo) {
    Surface(
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.1f),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(24.dp)) {
            Text("LOCATION LOCKED", style = MaterialTheme.typography.labelSmall)
            Spacer(modifier = Modifier.height(24.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                Text("DESIGNATION", style = MaterialTheme.typography.labelMedium, color = Color.Gray)
                Text(languageInfo.designationCode, style = MaterialTheme.typography.labelMedium, color = Color.Gray)
            }
            Text(cityName.uppercase(), style = MaterialTheme.typography.displayMedium, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(24.dp))
            Text("LANGUAGE PROTOCOL", style = MaterialTheme.typography.labelMedium, color = Color.Gray)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(languageInfo.language, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                languageInfo.variant?.let {
                    Spacer(modifier = Modifier.padding(horizontal = 4.dp))
                    Box(modifier = Modifier.border(1.dp, Color.White, RoundedCornerShape(4.dp)).padding(horizontal = 4.dp, vertical = 2.dp)) {
                        Text(it, style = MaterialTheme.typography.labelSmall)
                    }
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = "\"You will be mastering ${languageInfo.language} to survive the streets of $cityName.\"",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier
                    .alpha(0.7f)
                    .padding(start = 8.dp, end = 8.dp, top = 8.dp)
            )
        }
    }
}

@Composable
private fun InitializeButton(onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp),
        colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary),
        shape = RoundedCornerShape(12.dp)
    ) {
        Text("INITIALIZE", fontSize = 18.sp)
        Spacer(modifier = Modifier.padding(horizontal = 4.dp))
        Icon(Icons.Default.ArrowForward, contentDescription = null)
    }
}

@Composable
private fun ChangeCityButton(onClick: () -> Unit) {
    TextButton(onClick = onClick) {
        Text("CHANGE CITY", color = Color.Gray)
    }
}

@Preview(showBackground = true, uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES)
@Composable
fun ConfirmLanguageScreenPreview() {
    AppTheme {
        Scaffold(modifier = Modifier.background(Color.Black)) {
            ConfirmLanguageScreen(
                cityName = "Madrid",
                onInitialize = {},
                onChangeCity = {},
                modifier = Modifier.padding(it)
            )
        }
    }
}
