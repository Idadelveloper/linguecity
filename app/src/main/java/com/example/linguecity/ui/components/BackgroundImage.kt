package com.example.linguecity.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.linguecity.R

@Composable
fun BackgroundImage(modifier: Modifier = Modifier) {
    val imageRes = if (isSystemInDarkTheme()) {
        R.drawable.welcome_background
    } else {
        R.drawable.welcome_background_light
    }

    Image(
        painter = painterResource(id = imageRes),
        contentDescription = null,
        modifier = modifier
            .fillMaxSize()
            .blur(radius = 3.dp),
        contentScale = ContentScale.Crop
    )
}
