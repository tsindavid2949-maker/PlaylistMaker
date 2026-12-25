package com.example.playlistmaker.ui.search
import com.example.playlistmaker.domain.api.TracksRepository

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SearchViewModel(private val trackRepository: TracksRepository) : ViewModel() {
    private val _searchScreenState = MutableStateFlow<SearchState>(SearchState.Initial)
    val searchScreenState = _searchScreenState.asStateFlow()
    private var searchJob: Job? = null
    fun searchTracks(query: String) {
        if (query.isBlank()) { clearSearch(); return }
        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            _searchScreenState.value = SearchState.Searching
            try {
                val result = withContext(Dispatchers.IO) { trackRepository.searchTracksContains(query.trim()) }
                _searchScreenState.value = if (result.isEmpty()) SearchState.Fail(empty = true)
                    else SearchState.Success(result)
            } catch (e: CancellationException) { throw e }
            catch (e: Exception) { _searchScreenState.value = SearchState.Fail() }
        }
    }
    fun clearSearch() {
        searchJob?.cancel()
        _searchScreenState.value = SearchState.Initial
    }
}
