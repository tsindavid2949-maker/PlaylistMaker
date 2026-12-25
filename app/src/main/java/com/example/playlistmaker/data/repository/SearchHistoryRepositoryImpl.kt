package com.example.playlistmaker.data.repository
import com.example.playlistmaker.data.preferences.SearchHistoryPreferences
import com.example.playlistmaker.domain.api.SearchHistoryRepository
class SearchHistoryRepositoryImpl(private val preferences:SearchHistoryPreferences):SearchHistoryRepository {
 override fun getHistory()=preferences.entries
 override suspend fun addToHistory(word:String)=preferences.addEntry(word)
 override suspend fun clearHistory()=preferences.clear()
}
