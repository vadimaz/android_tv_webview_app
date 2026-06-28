package com.blogspot.vadimaz.androidtvwebviewapp.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
sealed interface Route : NavKey {
    @Serializable
    data object MainMenu : Route
    
    @Serializable
    data class WebView(val url: String) : Route
}
