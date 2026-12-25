package com.example.playlistmaker

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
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
                val result = trackRepository.searchTracksContains(query.trim())
                _searchScreenState.value = if (result.isEmpty()) SearchState.Fail("Ничего не найдено", true)
                    else SearchState.Success(result)
            } catch (e: CancellationException) { throw e }
            catch (e: Exception) { _searchScreenState.value = SearchState.Fail("Ошибка при поиске: ${e.message.orEmpty()}") }
        }
    }
    fun clearSearch() {
        searchJob?.cancel()
        _searchScreenState.value = SearchState.Initial
    }
    companion object {
        fun getViewModelFactory(): ViewModelProvider.Factory = viewModelFactory {
            initializer { SearchViewModel((this[APPLICATION_KEY] as MyApplication).getTracksRepository()) }
        }
    }
}
