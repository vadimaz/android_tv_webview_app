package com.blogspot.vadimaz.androidtvwebviewapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.adaptive.ExperimentalMaterial3AdaptiveApi
import androidx.compose.material3.adaptive.navigation3.ListDetailSceneStrategy
import androidx.compose.material3.adaptive.navigation3.rememberListDetailSceneStrategy
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import androidx.navigation3.runtime.entryProvider
import androidx.tv.material3.ExperimentalTvMaterial3Api
import androidx.tv.material3.MaterialTheme
import androidx.tv.material3.Surface
import com.blogspot.vadimaz.androidtvwebviewapp.navigation.Route
import com.blogspot.vadimaz.androidtvwebviewapp.ui.screens.MainMenuScreen
import com.blogspot.vadimaz.androidtvwebviewapp.ui.screens.WebViewScreen
import com.blogspot.vadimaz.androidtvwebviewapp.ui.theme.AndroidTVWebViewAppTheme

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalTvMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        // Handle the splash screen transition.
        installSplashScreen()
        
        super.onCreate(savedInstanceState)
        
        enableEdgeToEdge()
        
        setContent {
            AndroidTVWebViewAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    shape = MaterialTheme.shapes.extraSmall // Rectangular for TV
                ) {
                    AppNavigation()
                }
            }
        }
    }
}

@OptIn(ExperimentalTvMaterial3Api::class, ExperimentalMaterial3AdaptiveApi::class)
@Composable
fun AppNavigation() {
    val backStack = rememberNavBackStack(Route.MainMenu as Route)
    val listDetailStrategy = rememberListDetailSceneStrategy<NavKey>()

    NavDisplay(
        backStack = backStack,
        onBack = { 
            if (backStack.size > 1) {
                backStack.removeAt(backStack.size - 1)
            }
        },
        sceneStrategy = listDetailStrategy,
        entryProvider = entryProvider {
            entry<Route.MainMenu>(
                metadata = ListDetailSceneStrategy.listPane()
            ) {
                MainMenuScreen(
                    onNavigateToWebView = { url ->
                        backStack.add(Route.WebView(url))
                    }
                )
            }
            entry<Route.WebView>(
                metadata = ListDetailSceneStrategy.detailPane()
            ) { key ->
                WebViewScreen(
                    url = key.url,
                    onBack = {
                        backStack.removeAt(backStack.size - 1)
                    }
                )
            }
        }
    )
}
