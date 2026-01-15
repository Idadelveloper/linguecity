package com.example.linguecity.ui.screens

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
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.linguecity.R
import com.example.linguecity.ui.AuthViewModel
import com.example.linguecity.ui.theme.AppTheme

@Composable
fun AuthScreen(
    modifier: Modifier = Modifier,
    authViewModel: AuthViewModel = viewModel(),
    isNewUser: Boolean = true
) {
    var isNewUserTab by remember { mutableStateOf(isNewUser) }
    val uiState by authViewModel.uiState.collectAsState()

    if (uiState.error != null) {
        ErrorDialog(errorMessage = uiState.error!!, onDismiss = { authViewModel.clearError() })
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        AuthHeader()
        Spacer(modifier = Modifier.height(32.dp))
        AuthTabs(isNewUser = isNewUserTab, onTabSelected = { isNewUserTab = it })
        Spacer(modifier = Modifier.height(32.dp))
        AuthForm(isNewUser = isNewUserTab, authViewModel = authViewModel)
        Spacer(modifier = Modifier.height(32.dp))
        SocialLogins()
        Spacer(modifier = Modifier.height(16.dp))
        LegalText()
    }
}

@Composable
fun ErrorDialog(errorMessage: String, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(text = "Authentication Error") },
        text = { Text(text = errorMessage) },
        confirmButton = {
            Button(onClick = onDismiss) {
                Text("OK")
            }
        }
    )
}

@Composable
fun AuthHeader() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = "L!ngueCity", style = MaterialTheme.typography.headlineLarge)
        Text(text = "LANGUAGE IS POWER", style = MaterialTheme.typography.titleMedium)
    }
}

@Composable
fun AuthTabs(isNewUser: Boolean, onTabSelected: (Boolean) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center
    ) {
        Button(
            onClick = { onTabSelected(true) },
            colors = ButtonDefaults.buttonColors(
                containerColor = if (isNewUser) MaterialTheme.colorScheme.primary else Color.DarkGray
            ),
            shape = RoundedCornerShape(topStart = 12.dp, bottomStart = 12.dp)
        ) {
            Text(text = "NEW USER")
        }
        Button(
            onClick = { onTabSelected(false) },
            colors = ButtonDefaults.buttonColors(
                containerColor = if (!isNewUser) MaterialTheme.colorScheme.primary else Color.DarkGray
            ),
            shape = RoundedCornerShape(topEnd = 12.dp, bottomEnd = 12.dp)
        ) {
            Text(text = "RETURNING")
        }
    }
}

@Composable
fun AuthForm(isNewUser: Boolean, authViewModel: AuthViewModel) {
    val uiState by authViewModel.uiState.collectAsState()
    var passwordVisible by remember { mutableStateOf(false) }

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        if (isNewUser) {
            OutlinedTextField(
                value = uiState.name,
                onValueChange = { authViewModel.onNameChange(it) },
                label = { Text("NAME") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))
        }
        OutlinedTextField(
            value = uiState.email,
            onValueChange = { authViewModel.onEmailChange(it) },
            label = { Text("EMAIL") },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = uiState.password,
            onValueChange = { authViewModel.onPasswordChange(it) },
            label = { Text("PASSWORD") },
            trailingIcon = {
                val image = if (passwordVisible)
                    R.drawable.ic_visibility_off
                else R.drawable.ic_visibility

                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                    Icon(painterResource(id = image), contentDescription = null)
                }
            },
            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )
        TextButton(onClick = { /* TODO */ }) {
            Text(text = "Lost your credentials?", textAlign = TextAlign.End, modifier = Modifier.fillMaxWidth())
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = {
                if (isNewUser) {
                    authViewModel.signUp()
                } else {
                    authViewModel.signIn()
                }
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
        ) {
            Text(text = if (isNewUser) "SIGN UP" else "LOGIN")
        }
    }
}

@Composable
fun SocialLogins() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(text = "Or authenticate via")
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = { /* TODO */ },
            colors = ButtonDefaults.buttonColors(containerColor = Color.DarkGray),
            modifier = Modifier.fillMaxWidth(0.8f),
            shape = RoundedCornerShape(8.dp)
        ) {
            Icon(
                painter = painterResource(id = R.drawable.x_icon),
                contentDescription = "X Logo",
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "Sign in with X")
        }
    }
}

@Composable
fun LegalText() {
    Text(
        text = "By accessing the network, you agree to the Protocol Terms and Data Pact.",
        style = MaterialTheme.typography.bodySmall,
        textAlign = TextAlign.Center
    )
}

@Preview(showBackground = true, uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES)
@Composable
fun AuthScreenDarkPreview() {
    AppTheme {
        AuthScreen(isNewUser = true)
    }
}

@Preview(showBackground = true, uiMode = android.content.res.Configuration.UI_MODE_NIGHT_NO)
@Composable
fun AuthScreenLightPreview() {
    AppTheme {
        AuthScreen(isNewUser = false)
    }
}
