package com.example.playlistmaker.ui.search
import com.example.playlistmaker.domain.model.Track

sealed class SearchState {
    object Initial : SearchState()
    object Searching : SearchState()
    data class Success(val foundList: List<Track>) : SearchState()
    data class Fail(val empty: Boolean = false) : SearchState()
}
