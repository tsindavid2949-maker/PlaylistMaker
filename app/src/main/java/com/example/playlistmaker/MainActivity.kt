package com.example.playlistmaker

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val HeaderBlue = Color(0xFF356DE0)
private val MenuText = Color(0xFF1A1B22)
private val ArrowGray = Color(0xFF9B9DA4)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(android.graphics.Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.light(
                android.graphics.Color.TRANSPARENT,
                android.graphics.Color.TRANSPARENT
            )
        )
        setContent {
            MaterialTheme {
                MainScreen(
                    onSearchClick = {
                        startActivity(Intent(this, SearchActivity::class.java))
                    },
                    onPlaylistsClick = { showButtonToast(R.string.pm_playlists) },
                    onFavoritesClick = { showButtonToast(R.string.pm_favorites) },
                    onSettingsClick = {
                        startActivity(Intent(this, SettingsActivity::class.java))
                    }
                )
            }
        }
    }

    private fun showButtonToast(labelRes: Int) {
        Toast.makeText(
            this,
            getString(R.string.pm_button_pressed, getString(labelRes)),
            Toast.LENGTH_SHORT
        ).show()
    }
}

@Composable
fun MainScreen(
    onSearchClick: () -> Unit,
    onPlaylistsClick: () -> Unit,
    onFavoritesClick: () -> Unit,
    onSettingsClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(HeaderBlue)
            .windowInsetsPadding(WindowInsets.statusBars)
            .windowInsetsPadding(WindowInsets.displayCutout.only(WindowInsetsSides.Horizontal))
    ) {
        Box(
            modifier = Modifier.fillMaxWidth().height(70.dp).padding(horizontal = 16.dp),
            contentAlignment = Alignment.TopStart
        ) {
            Text(
                text = stringResource(R.string.pm_title),
                modifier = Modifier.padding(top = 14.dp),
                color = Color.White,
                fontSize = 22.sp,
                fontWeight = FontWeight.Medium
            )
        }
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .background(Color.White, RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                .windowInsetsPadding(WindowInsets.navigationBars)
                .padding(top = 8.dp)
        ) {
            MenuItem(R.string.pm_search, R.drawable.pm_ic_search, onSearchClick)
            MenuItem(R.string.pm_playlists, R.drawable.pm_ic_playlists, onPlaylistsClick)
            MenuItem(R.string.pm_favorites, R.drawable.pm_ic_favorite, onFavoritesClick)
            MenuItem(R.string.pm_settings, R.drawable.pm_ic_settings, onSettingsClick)
        }
    }
}

@Composable
private fun MenuItem(labelRes: Int, iconRes: Int, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 66.dp)
            .clickable(role = Role.Button, onClick = onClick)
            .padding(start = 30.dp, end = 30.dp, top = 12.dp, bottom = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(iconRes),
            contentDescription = null,
            tint = MenuText,
            modifier = Modifier.size(22.dp)
        )
        Spacer(Modifier.width(10.dp))
        Text(
            text = stringResource(labelRes),
            color = MenuText,
            fontSize = 22.sp,
            fontWeight = FontWeight.Normal,
            modifier = Modifier.weight(1f)
        )
        Spacer(Modifier.width(8.dp))
        Icon(
            painter = painterResource(R.drawable.pm_ic_chevron),
            contentDescription = null,
            tint = ArrowGray,
            modifier = Modifier.size(20.dp)
        )
    }
}
