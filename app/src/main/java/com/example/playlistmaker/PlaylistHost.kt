package com.example.playlistmaker

import android.app.Activity
import android.widget.Toast
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.core.view.WindowCompat
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState

// NavHost requires NavHostController, a subclass of NavController.
enum class PlaylistScreen(val route: String) {
    MAIN("main"),
    SEARCH("search"),
    SETTINGS("settings")
}

@Composable
fun PlaylistHost(navController: NavHostController) {
    val context = LocalContext.current
    val entry by navController.currentBackStackEntryAsState()
    val mainScreen = entry?.destination?.route.let {
        it == null || it == PlaylistScreen.MAIN.route
    }
    // White status-bar icons on the blue home screen; dark icons elsewhere.
    SideEffect {
        (context as? Activity)?.window?.let { window ->
            WindowCompat.getInsetsController(window, window.decorView)
                .isAppearanceLightStatusBars = !mainScreen
        }
    }
    fun showButtonToast(labelRes: Int) {
        Toast.makeText(
            context,
            context.getString(R.string.pm_button_pressed, context.getString(labelRes)),
            Toast.LENGTH_SHORT
        ).show()
    }

    NavHost(navController = navController, startDestination = PlaylistScreen.MAIN.route) {
        composable(PlaylistScreen.MAIN.route) {
            MainScreen(
                onSearchClick = { navController.openScreen(PlaylistScreen.SEARCH) },
                onPlaylistsClick = { showButtonToast(R.string.pm_playlists) },
                onFavoritesClick = { showButtonToast(R.string.pm_favorites) },
                onSettingsClick = { navController.openScreen(PlaylistScreen.SETTINGS) }
            )
        }
        composable(PlaylistScreen.SEARCH.route) {
            SearchScreen(onBackClick = { navController.goBack() })
        }
        composable(PlaylistScreen.SETTINGS.route) {
            SettingsScreen(onBackClick = { navController.goBack() })
        }
    }
}

private fun NavController.openScreen(screen: PlaylistScreen) {
    navigate(screen.route) { launchSingleTop = true }
}

private fun NavController.goBack() {
    popBackStack()
}
