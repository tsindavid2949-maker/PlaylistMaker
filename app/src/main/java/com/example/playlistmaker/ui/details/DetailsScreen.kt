package com.example.playlistmaker.ui.details
import com.example.playlistmaker.domain.model.Track
import com.example.playlistmaker.ui.ScreenLayout
import com.example.playlistmaker.R

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun DetailsScreen(track: Track, navigateBack: () -> Unit) {
    ScreenLayout(R.string.pm_details, navigateBack) {
        Column(Modifier.padding(16.dp)) {
            Text(track.trackName, fontSize = 22.sp)
            Text(track.artistName, fontSize = 16.sp)
            Text(track.trackTime, fontSize = 16.sp)
        }
    }
}
