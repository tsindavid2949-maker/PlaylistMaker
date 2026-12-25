package com.example.playlistmaker

sealed class SearchState {
    object Initial : SearchState()
    object Searching : SearchState()
    data class Success(val foundList: List<Track>) : SearchState()
    data class Fail(val error: String, val empty: Boolean = false) : SearchState()
}
