package com.example.playlistmaker

import kotlinx.coroutines.delay
import java.util.Locale

class TracksRepositoryImpl : TracksRepository {
    private val tracksDto = listOf(
        TrackDto(1, "Yesterday (Remastered 2009)", "The Beatles", 125000L),
        TrackDto(2, "Here Comes The Sun (Remastered...)", "The Beatles", 187000L),
        TrackDto(3, "No Reply", "The Beatles", 152000L),
        TrackDto(4, "Let It Be", "The Beatles", 243000L),
        TrackDto(5, "Girl", "The Beatles", 138000L),
        TrackDto(6, "Michelle", "The Beatles", 167000L),
        TrackDto(7, "Eleanor Rigby", "The Beatles", 198000L),
        TrackDto(8, "Come Together", "The Beatles", 259000L)
    )
    override suspend fun searchTracksContains(expression: String): List<Track> {
        delay(3000)
        return tracksDto.filter {
            it.trackName.contains(expression, ignoreCase = true) ||
                it.artistName.contains(expression, ignoreCase = true)
        }.map {
            val seconds = it.trackTimeMillis / 1000
            Track(it.id, it.trackName, it.artistName,
                String.format(Locale.ROOT, "%02d:%02d", seconds / 60, seconds % 60))
        }
    }
}
