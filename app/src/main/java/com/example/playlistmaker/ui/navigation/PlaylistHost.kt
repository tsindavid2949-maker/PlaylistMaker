package com.example.playlistmaker.ui.navigation
import com.example.playlistmaker.domain.model.Track
import com.example.playlistmaker.ui.search.SearchViewModel
import com.example.playlistmaker.ui.search.SearchScreen
import com.example.playlistmaker.ui.main.MainScreen
import com.example.playlistmaker.ui.settings.SettingsScreen
import com.example.playlistmaker.ui.details.DetailsScreen
import com.example.playlistmaker.R

import android.app.Activity
import android.net.Uri
import com.google.gson.Gson
import androidx.navigation.NavType
import androidx.navigation.navArgument
import androidx.compose.runtime.remember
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
    SETTINGS("settings"),
    DETAILS("details/{trackJson}")
}

@Composable
fun PlaylistHost(navController: NavHostController, searchViewModel: SearchViewModel) {
    val gson = remember { Gson() }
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
                onSearchClick = { searchViewModel.clearSearch(); navController.openScreen(PlaylistScreen.SEARCH) },
                onPlaylistsClick = { showButtonToast(R.string.pm_playlists) },
                onFavoritesClick = { showButtonToast(R.string.pm_favorites) },
                onSettingsClick = { navController.openScreen(PlaylistScreen.SETTINGS) }
            )
        }
        composable(PlaylistScreen.SEARCH.route) {
            SearchScreen(searchViewModel, navigateToDetailScreen = { track ->
                navController.navigate("details/${Uri.encode(gson.toJson(track))}") { launchSingleTop = true }
            }, onBackClick = { searchViewModel.clearSearch(); navController.goBack() })
        }
        composable(PlaylistScreen.DETAILS.route, arguments = listOf(navArgument("trackJson") { type = NavType.StringType })) { entry ->
            val track = entry.arguments?.getString("trackJson")?.let { gson.fromJson(it, Track::class.java) }
            if (track != null) DetailsScreen(track) { navController.goBack() }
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
