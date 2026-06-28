package com.blogspot.vadimaz.androidtvwebviewapp.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.tv.material3.*
import com.blogspot.vadimaz.androidtvwebviewapp.ui.theme.AndroidTVWebViewAppTheme

data class MenuItem(
    val title: String,
    val icon: ImageVector,
    val url: String
)

val MenuItems = listOf(
    MenuItem("Home", Icons.Rounded.Home, "https://www.google.com"),
    MenuItem("Search", Icons.Rounded.Search, "https://www.wikipedia.org"),
    MenuItem("Settings", Icons.Rounded.Settings, "https://www.android.com"),
    MenuItem("Favorite", Icons.Rounded.Favorite, "https://www.github.com"),
    MenuItem("Star", Icons.Rounded.Star, "https://www.kotlinlang.org"),
    MenuItem("Info", Icons.Rounded.Info, "https://developer.android.com"),
    MenuItem("Person", Icons.Rounded.Person, "https://www.medium.com"),
    MenuItem("Play", Icons.Rounded.PlayArrow, "https://www.youtube.com")
)

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
fun MainMenuScreen(
    onNavigateToWebView: (String) -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "WebView Hub",
                style = MaterialTheme.typography.displayMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 32.dp)
            )

            LazyVerticalGrid(
                columns = GridCells.Fixed(4),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(24.dp),
                horizontalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                items(MenuItems) { item ->
                    MenuButton(item = item, onClick = { onNavigateToWebView(item.url) })
                }
            }
        }
    }
}

@OptIn(ExperimentalTvMaterial3Api::class)
@Composable
fun MenuButton(
    item: MenuItem,
    onClick: () -> Unit
) {
    var isFocused by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(if (isFocused) 1.1f else 1.0f, label = "scale")

    Surface(
        onClick = onClick,
        modifier = Modifier
            .scale(scale)
            .onFocusChanged { isFocused = it.isFocused }
            .aspectRatio(1.2f),
        colors = ClickableSurfaceDefaults.colors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant,
            focusedContainerColor = MaterialTheme.colorScheme.primaryContainer,
            pressedContainerColor = MaterialTheme.colorScheme.primary
        ),
        shape = ClickableSurfaceDefaults.shape(MaterialTheme.shapes.medium),
        border = ClickableSurfaceDefaults.border(
            focusedBorder = Border(
                androidx.compose.foundation.BorderStroke(2.dp, MaterialTheme.colorScheme.primary)
            )
        )
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = item.icon,
                contentDescription = null,
                modifier = Modifier.size(48.dp),
                tint = if (isFocused) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = item.title,
                style = MaterialTheme.typography.labelLarge.copy(fontSize = 18.sp),
                color = if (isFocused) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }
    }
}

@Preview(device = "id:tv_1080p")
@Composable
fun MainMenuScreenPreview() {
    AndroidTVWebViewAppTheme {
        MainMenuScreen(onNavigateToWebView = {})
    }
}
