package com.example.playlistmaker.data.repository
import com.example.playlistmaker.domain.model.Track
import com.example.playlistmaker.domain.api.TracksRepository
import com.example.playlistmaker.data.Storage

import kotlinx.coroutines.delay
import java.util.Locale

class TracksRepositoryImpl(private val storage: Storage) : TracksRepository {
    override suspend fun searchTracksContains(expression: String): List<Track> {
        delay(3000)
        return storage.tracksDto.filter {
            it.trackName.contains(expression, ignoreCase = true) ||
                it.artistName.contains(expression, ignoreCase = true)
        }.map {
            val seconds = it.trackTimeMillis / 1000
            Track(it.id, it.trackName, it.artistName,
                String.format(Locale.ROOT, "%02d:%02d", seconds / 60, seconds % 60))
        }
    }
}
