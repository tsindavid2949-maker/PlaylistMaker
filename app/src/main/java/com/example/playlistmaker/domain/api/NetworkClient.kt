package com.example.playlistmaker.domain.api
import com.example.playlistmaker.domain.model.Track
interface NetworkClient { suspend fun search(expression:String):List<Track> }
