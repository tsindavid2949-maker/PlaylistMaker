package com.example.playlistmaker

interface TracksRepository {
    suspend fun searchTracksContains(expression: String): List<Track>
}
