package com.example.linguecity.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.linguecity.ui.components.ActionButtons
import com.example.linguecity.ui.components.BackgroundImage
import com.example.linguecity.ui.components.Branding
import com.example.linguecity.ui.theme.AppTheme

@Composable
fun WelcomeScreen(
    modifier: Modifier = Modifier,
    onSignUpClick: () -> Unit = {},
    onLoginClick: () -> Unit = {}
) {
    Box(
        modifier = modifier.fillMaxSize()
    ) {
        BackgroundImage()
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Branding()
            Spacer(modifier = Modifier.height(32.dp))
            ActionButtons(
                onPrimaryClick = onSignUpClick,
                primaryText = "SIGN UP",
                onSecondaryClick = onLoginClick,
                secondaryText = "LOG IN"
            )
        }
    }
}

@Preview(showBackground = true, uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES)
@Composable
fun WelcomeScreenDarkPreview() {
    AppTheme {
        WelcomeScreen()
    }
}

@Preview(showBackground = true, uiMode = android.content.res.Configuration.UI_MODE_NIGHT_NO)
@Composable
fun WelcomeScreenLightPreview() {
    AppTheme {
        WelcomeScreen()
    }
}
