package com.example.playlistmaker.ui.search
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.playlistmaker.domain.api.*
import kotlinx.coroutines.*
import kotlinx.coroutines.flow.*
class SearchViewModel(private val trackRepository:TracksRepository,private val historyRepository:SearchHistoryRepository):ViewModel(){
 private val _searchScreenState=MutableStateFlow<SearchState>(SearchState.Initial)
 val searchScreenState=_searchScreenState.asStateFlow()
 val history=historyRepository.getHistory()
 private var lastQuery=""
 fun retry(){if(lastQuery.isNotBlank())searchTracks(lastQuery)}
 private var searchJob:Job?=null
 fun searchTracks(query:String,debounce:Boolean=false){
  searchJob?.cancel();if(query.isBlank()){clearSearch();return}
  lastQuery=query.trim()
  _searchScreenState.value=SearchState.Searching
  searchJob=viewModelScope.launch {
   try { if(debounce)delay(500);val result=withContext(Dispatchers.IO){trackRepository.searchTracks(query.trim())};historyRepository.addToHistory(query.trim());_searchScreenState.value=if(result.isEmpty())SearchState.Fail(empty=true)else SearchState.Success(result) }
   catch(e:CancellationException){throw e}catch(e:Exception){_searchScreenState.value=SearchState.Fail()}
  }
 }
 fun clearSearch(){searchJob?.cancel();lastQuery="";_searchScreenState.value=SearchState.Initial}
 fun clearHistory(){viewModelScope.launch{historyRepository.clearHistory()}}
}
