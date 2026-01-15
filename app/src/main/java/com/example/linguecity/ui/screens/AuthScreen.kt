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
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.linguecity.R
import com.example.linguecity.ui.theme.AppTheme

@Composable
fun AuthScreen(
    modifier: Modifier = Modifier,
    isNewUser: Boolean
) {
    var isNewRecruit by remember { mutableStateOf(isNewUser) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        AuthHeader()
        Spacer(modifier = Modifier.height(32.dp))
        AuthTabs(isNewRecruit = isNewRecruit, onTabSelected = { isNewRecruit = it })
        Spacer(modifier = Modifier.height(32.dp))
        AuthForm(isNewRecruit = isNewRecruit)
        Spacer(modifier = Modifier.height(32.dp))
        SocialLogins()
        Spacer(modifier = Modifier.height(16.dp))
        LegalText()
    }
}

@Composable
fun AuthHeader() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = "L!ngueCity", style = MaterialTheme.typography.displayMedium)
        Text(text = "LANGUAGE IS POWER", style = MaterialTheme.typography.bodySmall)
    }
}

@Composable
fun AuthTabs(isNewRecruit: Boolean, onTabSelected: (Boolean) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center
    ) {
        Button(
            onClick = { onTabSelected(true) },
            colors = ButtonDefaults.buttonColors(
                containerColor = if (isNewRecruit) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                contentColor = if (isNewRecruit) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
            ),
            shape = RoundedCornerShape(topStart = 12.dp, bottomStart = 12.dp)
        ) {
            Text(text = "NEW USER")
        }
        Button(
            onClick = { onTabSelected(false) },
            colors = ButtonDefaults.buttonColors(
                containerColor = if (!isNewRecruit) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surfaceVariant,
                contentColor = if (!isNewRecruit) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurfaceVariant
            ),
            shape = RoundedCornerShape(topEnd = 12.dp, bottomEnd = 12.dp)
        ) {
            Text(text = "RETURNING")
        }
    }
}

@Composable
fun AuthForm(isNewRecruit: Boolean) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var confirmPasswordVisible by remember { mutableStateOf(false) }

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("EMAIL") },
            leadingIcon = { Icon(painterResource(id = R.drawable.ic_person), contentDescription = null) },
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("PASSCODE") },
            leadingIcon = { Icon(painterResource(id = R.drawable.ic_lock), contentDescription = null) },
            trailingIcon = {
                val image = if (passwordVisible)
                    R.drawable.ic_visibility_off
                else R.drawable.ic_visibility
                val description = if (passwordVisible) "Hide password" else "Show password"

                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                    Icon(painter = painterResource(id = image), contentDescription = description)
                }
            },
            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            modifier = Modifier.fillMaxWidth()
        )
        if (isNewRecruit) {
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(
                value = confirmPassword,
                onValueChange = { confirmPassword = it },
                label = { Text("CONFIRM PASSCODE") },
                leadingIcon = { Icon(painterResource(id = R.drawable.ic_lock), contentDescription = null) },
                trailingIcon = {
                    val image = if (confirmPasswordVisible)
                        R.drawable.ic_visibility_off
                    else R.drawable.ic_visibility
                    val description = if (confirmPasswordVisible) "Hide password" else "Show password"

                    IconButton(onClick = { confirmPasswordVisible = !confirmPasswordVisible }) {
                        Icon(painter = painterResource(id = image), contentDescription = description)
                    }
                },
                visualTransformation = if (confirmPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth()
            )
        }
        TextButton(onClick = { /* TODO */ }) {
            Text(text = "Lost your credentials?", textAlign = TextAlign.End, modifier = Modifier.fillMaxWidth())
        }
        Spacer(modifier = Modifier.height(16.dp))
        Button(
            onClick = { /* TODO */ },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
        ) {
            Text(text = if (isNewRecruit) "REGISTER" else "LOG IN")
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
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.surfaceContainer,
                contentColor = MaterialTheme.colorScheme.onSecondaryContainer
            ),
            modifier = Modifier.fillMaxWidth(0.8f),
            shape = RoundedCornerShape(8.dp)
        ) {
            Icon(
                painter = painterResource(id = R.drawable.x_icon),
                contentDescription = "X Logo",
                modifier = Modifier.size(ButtonDefaults.IconSize)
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
        AuthScreen(isNewUser = true)
    }
}
