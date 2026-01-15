package com.example.linguecity.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.ripple.rememberRipple
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.linguecity.R
import com.example.linguecity.ui.theme.AppTheme
import kotlinx.coroutines.launch

data class City(
    val name: String,
    val tagline: String,
    val imageRes: Int
)

private val cities = listOf(
    City("Paris", "The City of Light", R.drawable.paris),
    City("Madrid", "The Golden Metropolis", R.drawable.madrid),
    City("Yaoundé", "The City of Seven Hills", R.drawable.yaounde)
)

@Composable
fun DestinationSelectScreen(
    modifier: Modifier = Modifier,
    onCitySelected: (String) -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedCity by remember { mutableStateOf<City?>(null) }
    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()

    val filteredCities = remember(searchQuery) {
        if (searchQuery.isBlank()) {
            cities
        } else {
            cities.filter { it.name.contains(searchQuery, ignoreCase = true) }
        }
    }

    LaunchedEffect(searchQuery) {
        if (searchQuery.isNotBlank()) {
            val cityIndex = cities.indexOfFirst { it.name.contains(searchQuery, ignoreCase = true) }
            if (cityIndex != -1) {
                listState.animateScrollToItem(cityIndex)
            }
        }
    }

    Scaffold(
        modifier = modifier.fillMaxSize(),
        bottomBar = {
            Button(
                onClick = { selectedCity?.let { onCitySelected(it.name) } },
                enabled = selectedCity != null,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.primary)
            ) {
                Text("START JOURNEY")
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp)
        ) {
            ScreenHeader()
            Spacer(modifier = Modifier.height(24.dp))
            SearchTextField(value = searchQuery, onValueChange = { searchQuery = it })
            Spacer(modifier = Modifier.height(24.dp))
            CitySelectionList(
                listState = listState,
                cities = filteredCities,
                selectedCity = selectedCity,
                onCitySelected = { city ->
                    selectedCity = city
                }
            )
        }
    }
}

@Composable
fun ScreenHeader() {
    Text(
        buildAnnotatedString {
            append("Choose Your\n")
            withStyle(style = SpanStyle(color = MaterialTheme.colorScheme.primary)) {
                append("First Landing")
            }
        },
        style = MaterialTheme.typography.displaySmall,
        fontWeight = FontWeight.Bold
    )
}

@Composable
fun SearchTextField(value: String, onValueChange: (String) -> Unit) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier.fillMaxWidth(),
        placeholder = { Text("Search destination...") },
        leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search") },
        shape = RoundedCornerShape(12.dp)
    )
}

@Composable
fun CitySelectionList(
    listState: LazyListState,
    cities: List<City>,
    selectedCity: City?,
    onCitySelected: (City) -> Unit
) {
    LazyColumn(state = listState, verticalArrangement = Arrangement.spacedBy(16.dp)) {
        itemsIndexed(cities) { _, city ->
            CityCard(
                city = city,
                isSelected = city == selectedCity,
                onSelected = { onCitySelected(city) }
            )
        }
    }
}

@Composable
fun CityCard(city: City, isSelected: Boolean, onSelected: () -> Unit) {
    val borderModifier = if (isSelected) {
        Modifier.border(2.dp, MaterialTheme.colorScheme.primary, RoundedCornerShape(16.dp))
    } else {
        Modifier
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(150.dp)
            .clip(RoundedCornerShape(16.dp))
            .then(borderModifier)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = rememberRipple(),
                onClick = onSelected
            )
    ) {
        Image(
            painter = painterResource(id = city.imageRes),
            contentDescription = city.name,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            contentAlignment = Alignment.BottomStart
        ) {
            Column {
                Text(text = city.name.uppercase(), style = MaterialTheme.typography.headlineMedium, color = Color.White, fontWeight = FontWeight.Bold)
                Text(text = city.tagline, style = MaterialTheme.typography.bodyLarge, color = Color.White)
            }
            if (isSelected) {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = "Selected",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.align(Alignment.BottomEnd)
                )
            }
        }
    }
}

@Preview(showBackground = true, uiMode = android.content.res.Configuration.UI_MODE_NIGHT_YES)
@Composable
fun DestinationSelectScreenPreview() {
    AppTheme {
        DestinationSelectScreen(onCitySelected = {})
    }
}
